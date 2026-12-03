package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.oeis.BalancedTernaryCode;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a001.A001477;

/**
 * A134026 Numbers that are in balanced ternary representation longer than in ternary representation.
 * @author Gregory Morse
 */
public class A134026 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A134026() {
    super(1, 0, new A001477(), n -> Functions.DIGIT_LENGTH.i(3, BalancedTernaryCode.encode(n)) > Functions.DIGIT_LENGTH.i(3, n));
  }
}
