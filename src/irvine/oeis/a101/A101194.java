package irvine.oeis.a101;

/**
 * A101194 G.f. defined as the limit: A(x) = lim_{n-&gt;oo} F(n)^(1/5^(n-1)) where F(n) is the n-th iteration of: F(0) = 1, F(n) = F(n-1)^5 + (5x)^((5^n-1)/4) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A101194 extends A101189 {

  /** Construct the sequence. */
  public A101194() {
    super(5, 1);
  }
}
