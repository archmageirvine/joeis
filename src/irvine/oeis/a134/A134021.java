package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.oeis.BalancedTernaryCode;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A134021 Length of n in balanced ternary representation.
 * @author Gregory Morse
 */
public class A134021 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A134021() {
    super(0, new A001477(), n -> Functions.DIGIT_LENGTH.z(3, BalancedTernaryCode.encode(n)));
  }
}
