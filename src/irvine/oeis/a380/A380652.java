package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.transform.BinomialTransformTerms.Parity;

/**
 * A380652 Shifts left one place under the inverse modulo 2 binomial transform.
 * @author Gregory Morse
 */
public class A380652 extends CachedSequence {

  /** Construct the sequence. */
  public A380652() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int target = index.intValueExact();
    for (int j = values().size() + getOffset(); j < target; ++j) {
      a(j);
    }
    final long n = target;
    return n == 0 ? Z.ONE : BinomialTransformTerms.parity(n - 1, Parity.INVERSE, this::a);
  }
}
