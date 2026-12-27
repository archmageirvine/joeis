package irvine.oeis.a330;

import irvine.math.function.Functions;
import irvine.oeis.LeastUnusedPositiveSequence;

/**
 * A330530 Lexicographically earliest sequence of distinct positive integers such that the product of two consecutive terms is always divisible by 4.
 * @author Gregory Morse
 */
public class A330530 extends LeastUnusedPositiveSequence {

  private final int mModulus;
  private int mPrev = 0;

  protected A330530(final int modulus) {
    mModulus = modulus;
  }

  @Override
  protected int select() {
    mPrev = leastUnusedMultiple(mModulus / Functions.GCD.i(mModulus, mPrev));
    return mPrev;
  }

  /** Construct the sequence. */
  public A330530() {
    this(4);
  }
}
