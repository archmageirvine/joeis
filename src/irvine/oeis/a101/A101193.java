package irvine.oeis.a101;

/**
 * A101193 G.f. defined as the limit: A(x) = lim_{n-&gt;oo} F(n)^(1/4^(n-1)) where F(n) is the n-th iteration of: F(0) = 1, F(n) = F(n-1)^4 + (4x)^((4^n-1)/3) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A101193 extends A101189 {

  /** Construct the sequence. */
  public A101193() {
    super(4, 1);
  }
}
