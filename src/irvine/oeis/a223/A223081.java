package irvine.oeis.a223;

import irvine.math.function.Functions;
import irvine.oeis.base.DistinctDigitSequence;

/**
 * A223081 Numbers n with distinct digits such that n divides the reversal of n.
 * @author Georg Fischer
 */
public class A223081 extends DistinctDigitSequence {

  /** Construct the sequence. */
  public A223081() {
    super("0123456789", n -> Functions.REVERSE.l(n) % n == 0);
  }
}
