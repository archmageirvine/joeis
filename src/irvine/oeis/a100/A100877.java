package irvine.oeis.a100;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A100877 Greater of two consecutive primes of form 4k+3 and 4k+1 respectively.
 * @author Gregory Morse
 */
public class A100877 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A100877() {
    super(1, 2, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    return p.mod(4) == 3 && q.mod(4) == 1;
  }
}
