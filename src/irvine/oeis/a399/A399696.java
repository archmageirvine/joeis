package irvine.oeis.a399;

import irvine.math.z.Z;
import irvine.oeis.a037.A037843;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A399696 Number of ordered antichain covers of a labeled n-element set.
 * @author Gregory Morse
 */
public class A399696 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A399696() {
    super(0, new A037843(), 0);
  }

  @Override
  public Z next() {
    final Z t = super.next();
    // At n = 0 only the empty family is counted, not {empty set}.
    return mTerms.size() == 1 ? Z.ONE : t;
  }
}
