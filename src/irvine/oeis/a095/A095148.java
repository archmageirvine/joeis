package irvine.oeis.a095;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A095148 Shifts left under antidiagonal sums of the table (A095788) of iterated binomial transforms of this sequence.
 * @author Gregory Morse
 */
public class A095148 extends CachedSequence {

  /** Construct the sequence. */
  public A095148() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n == 0 ? Z.ONE : Integers.SINGLETON.sum(0, n - 1, j -> BinomialTransformTerms.weighted(n - 1 - j, j, this::a));
  }
}
