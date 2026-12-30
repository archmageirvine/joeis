package irvine.oeis.a381;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A381420 a(1) = 1, a(2) = 3; for n &gt; 2, a(n) is the smallest unused positive number that shares a factor with a(n-1) and has a different binary weight than a(n-1).
 * @author Gregory Morse
 */
public class A381420 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A381420() {
    super(3);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Integer.bitCount(k) != Integer.bitCount(last) && Functions.GCD.i(last, k) > 1;
  }
}
