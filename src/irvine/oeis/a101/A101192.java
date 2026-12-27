package irvine.oeis.a101;

/**
 * A101192 G.f. defined as the limit: A(x) = lim_{n-&gt;oo} F(n)^(1/3^(n-1)) where F(n) is the n-th iteration of: F(0) = 1, F(n) = F(n-1)^3 + (3x)^((3^n-1)/2) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A101192 extends A101189 {

  /** Construct the sequence. */
  public A101192() {
    super(3, 1);
  }
}
