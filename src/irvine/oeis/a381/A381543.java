package irvine.oeis.a381;

/**
 * A381543 Numbers &gt; 1 whose greatest prime index (A061395), number of distinct prime factors (A001221), and greatest prime multiplicity (A051903) are all equal.
 * @author Gregory Morse
 */
public class A381543 extends A381542 {

  @Override
  protected int minExponent(final int k, final int i) {
    return 1;
  }
}
