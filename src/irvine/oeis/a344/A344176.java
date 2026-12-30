package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A344176 Alternating parity Yellowstone permutation: a(n) = n if n &lt;= 3, otherwise the smallest number not occurring earlier having at least one common factor with a(n-2), but none with a(n-1), with the condition that the terms in the sequence alternate parity.
 * @author Gregory Morse
 */
public class A344176 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A344176() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return n == 3 || (((k ^ last) & 1) != 0 && Functions.GCD.i(k, older) > 1 && Functions.GCD.i(k, last) == 1);
  }
}
