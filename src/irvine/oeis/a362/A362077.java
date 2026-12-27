package irvine.oeis.a362;

import irvine.math.function.Function1;
import irvine.math.function.Functions;
import irvine.oeis.LeastUnusedPositiveSequence;

/**
 * A362077 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number that has not yet appeared that is a multiple of Omega(a(n-1)).
 * @author Gregory Morse
 */
public class A362077 extends LeastUnusedPositiveSequence {

  private final Function1 mFunction;
  private int mPrevious;

  protected A362077(final Function1 function, final int first) {
    mFunction = function;
    mPrevious = first - 1;
  }

  /** Construct the sequence. */
  public A362077() {
    this(Functions.BIG_OMEGA, 1);
  }

  @Override
  protected int select() {
    mPrevious = mPrevious < 2 ? mPrevious + 1 : leastUnusedMultiple(mFunction.i(mPrevious));
    return mPrevious;
  }
}
