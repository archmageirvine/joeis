package irvine.oeis.a230;

import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A230254 Number of ways to write n = p + q with p and (p+1)*q/2 + 1 both prime.
 * @author Gregory Morse
 */
public class A230254 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A230254() {
    super(1, k -> Predicates.PRIME.is(k), k -> k > 0);
  }

  @Override
  protected boolean acceptPair(final int x, final int y) {
    return ((x & 1) != 0 || (y & 1) == 0) && Predicates.PRIME.is((x + 1L) * y / 2 + 1);
  }
}
