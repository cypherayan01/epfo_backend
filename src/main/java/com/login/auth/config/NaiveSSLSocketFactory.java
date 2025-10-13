package com.login.auth.config;

import java.security.SecureRandom;
import java.security.cert.X509Certificate;

import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

public class NaiveSSLSocketFactory extends SSLSocketFactory {
	private SSLSocketFactory socketFactory;

	public NaiveSSLSocketFactory() throws Exception {
		SSLContext ctx = SSLContext.getInstance("TLS");
		ctx.init(null, new TrustManager[] { new X509TrustManager() {
			public void checkClientTrusted(X509Certificate[] xcs, String string) {
			}

			public void checkServerTrusted(X509Certificate[] xcs, String string) {
			}

			public X509Certificate[] getAcceptedIssuers() {
				return new X509Certificate[0];
			}
		} }, new SecureRandom());
		socketFactory = ctx.getSocketFactory();
	}

	@Override
	public String[] getDefaultCipherSuites() {
		return socketFactory.getDefaultCipherSuites();
	}

	@Override
	public String[] getSupportedCipherSuites() {
		return socketFactory.getSupportedCipherSuites();
	}

	@Override
	public java.net.Socket createSocket(java.net.Socket socket, String host, int port, boolean autoClose)
			throws java.io.IOException {
		return socketFactory.createSocket(socket, host, port, autoClose);
	}

	@Override
	public java.net.Socket createSocket(String host, int port) throws java.io.IOException {
		return socketFactory.createSocket(host, port);
	}

	@Override
	public java.net.Socket createSocket(String host, int port, java.net.InetAddress localHost, int localPort)
			throws java.io.IOException {
		return socketFactory.createSocket(host, port, localHost, localPort);
	}

	@Override
	public java.net.Socket createSocket(java.net.InetAddress host, int port) throws java.io.IOException {
		return socketFactory.createSocket(host, port);
	}

	@Override
	public java.net.Socket createSocket(java.net.InetAddress address, int port, java.net.InetAddress localAddress,
			int localPort) throws java.io.IOException {
		return socketFactory.createSocket(address, port, localAddress, localPort);
	}
}