package irvine.oeis.a158;

/**
 * A158109 G.f.: A(x) = exp(Sum_{n&gt;=1} C(2n-1,n)*L(n)*x^n/n) such that Sum_{n&gt;=1} L(n)*x^n/n = log(1+x*A(x)) where L(n) = A158259(n) and C(2n-1,n) = A001700(n-1).
 * @author Gregory Morse
 */
public class A158109 extends A158107 {

  /** Construct the sequence. */
  public A158109() {
    super(new A158259());
  }
}
