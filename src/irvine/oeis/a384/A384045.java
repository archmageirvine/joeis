package irvine.oeis.a384;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A384045 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest unused positive number that shares a factor with a(n-1) if it is greater than it, else it is coprime to a(n-1) if it is less than it.
 * @author Gregory Morse
 */
public class A384045 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A384045() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return (Functions.GCD.i(last, k) > 1) == (k > last);
  }
}
