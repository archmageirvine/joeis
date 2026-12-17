package irvine.oeis.a223;

import irvine.math.function.Functions;
import irvine.oeis.base.DistinctDigitSequence;

/**
 * A223080 Numbers n with distinct digits such that the reversal of n divides n.
 * @author Georg Fischer
 */
public class A223080 extends DistinctDigitSequence {

  /** Construct the sequence. */
  public A223080() {
    super("0123456789", n -> n % Functions.REVERSE.l(n) == 0);
  }
}
