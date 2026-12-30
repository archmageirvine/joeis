package irvine.oeis.a381;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A381419 a(1) = 1; for n &gt; 1, a(n) is the smallest unused positive number that is coprime to a(n-1) and has a different binary weight than a(n-1).
 * @author Gregory Morse
 */
public class A381419 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A381419() {
    super(3);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Integer.bitCount(last) != Integer.bitCount(k) && Functions.GCD.i(last, k) == 1;
  }
}
