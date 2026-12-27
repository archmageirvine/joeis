package irvine.oeis.a145;

import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A145993 Primes that start a run of at least 2 consecutive primes of the form 4k+3.
 * @author Gregory Morse
 */
public class A145993 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A145993() {
    super(1, 1, 8);
  }

  @Override
  protected boolean condition() {
    return mTerms[mCix].mod(4) == 3 && mTerms[(mCix + 1) & mMask].mod(4) == 3 && mTerms[(mCix - 1) & mMask].mod(4) != 3;
  }
}
