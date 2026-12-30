package irvine.oeis.a379;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A379165 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest unused positive number that is either coprime to both a(n-1) and a(n-2) or shares a factor with both a(n-1) and a(n-2).
 * @author Gregory Morse
 */
public class A379165 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A379165() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return (Functions.GCD.i(last, k) > 1) == (Functions.GCD.i(older, k) > 1);
  }
}
