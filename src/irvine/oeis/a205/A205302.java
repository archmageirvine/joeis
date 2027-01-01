package irvine.oeis.a205;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A205302 Greater of Hamming's twin primes.
 * @author Gregory Morse
 */
public class A205302 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A205302() {
    super(1, 2, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    return p.xor(q).bitCount() == 1;
  }
}
