package irvine.oeis.a326;

/**
 * A326429 E.g.f.: A(x) = sin(-1) + Sum_{n&gt;=0} sin(x^n) * real( (x^n + i)^n ) / n!, an even function, showing only the coefficients of x^(2*n)/(2*n)! in A(x) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A326429 extends A326425 {

  /** Construct the sequence. */
  public A326429() {
    super(1);
  }

  @Override
  protected int degree(final int n) {
    return 2 * n;
  }

  @Override
  protected int sign(final int u, final int v) {
    if ((u & 1) != 0 || (v & 1) == 0) {
      return 0;
    }
    return ((u + v) & 2) == 0 ? 1 : -1;
  }
}
