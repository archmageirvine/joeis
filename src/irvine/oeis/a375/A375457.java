package irvine.oeis.a375;

/**
 * A375457 Expansion of the g.f. A(x) with the property that the sum of the first n coefficients in A(x/n)^n equals n for n &gt;= 1.
 * @author Gregory Morse
 */
public class A375457 extends A375448 {

  @Override
  protected long target(final long n) {
    return n;
  }
}
