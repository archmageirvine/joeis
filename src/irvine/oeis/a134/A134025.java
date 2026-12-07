package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.oeis.BalancedTernaryCode;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a001.A001477;

/**
 * A134025 Numbers for which the balanced ternary representation is the same length as the ternary representation.
 * @author Gregory Morse
 */
public class A134025 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A134025() {
    super(0, 0, new A001477(), n -> Functions.DIGIT_LENGTH.i(3, BalancedTernaryCode.encode(n)) == Functions.DIGIT_LENGTH.i(3, n));
  }
}
