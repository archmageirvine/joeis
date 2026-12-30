package irvine.oeis.a206;

/**
 * A206725 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * Product_{k=0..n-1} A(u(n)^k*x), where u(n) = exp(2*Pi*I/n) is an n-th root of unity.
 * @author Gregory Morse
 */
public class A206725 extends A206724 {

  /** Construct the sequence. */
  public A206725() {
    super(false);
  }
}
