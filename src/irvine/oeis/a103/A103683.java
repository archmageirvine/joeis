package irvine.oeis.a103;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A103683 a(1)=1, a(2)=2, a(3)=3, a(n) = smallest positive integer not occurring earlier in sequence and coprime to a(n-1), a(n-2) and a(n-3).
 * @author Gregory Morse
 */
public class A103683 extends GreedyAdjacentSequence {

  private int mThird = 1;

  /** Construct the sequence. */
  public A103683() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    if (Functions.GCD.i(last, k) != 1 || Functions.GCD.i(older, k) != 1 || Functions.GCD.i(mThird, k) != 1) {
      return false;
    }
    mThird = older;
    return true;
  }
}
