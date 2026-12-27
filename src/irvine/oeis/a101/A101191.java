package irvine.oeis.a101;

/**
 * A101191 G.f.: A(x) = Sum_{n&gt;=0}a(n)/2^A004134(n)*x^n = limit_{n-&gt;oo} F(n)^(1/2^(n+1)) where F(n) is the n-th iteration of: F(0) = 1, F(n) = F(n-1)^2 + x^(2^n-1) for n&gt;=1.
 * @author Gregory Morse
 */
public class A101191 extends A101189 {

  /** Construct the sequence. */
  public A101191() {
    super(2, 4);
  }
}
