package irvine.oeis.a375;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A375890 a(1) = 1; for n &gt; 1, a(n) is the smallest unused positive number such that a(n) is coprime to a(n-1) and (a(n) AND a(n-1)) = min(a(n), a(n-1)), where AND is the binary AND operation.
 * @author Gregory Morse
 */
public class A375890 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A375890() {
    super(3);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return (last & k) == Math.min(last, k) && Functions.GCD.i(last, k) == 1;
  }
}
