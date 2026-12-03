package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.oeis.BalancedTernaryCode;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A134028 Reversal of n in balanced ternary representation.
 * @author Gregory Morse
 */
public class A134028 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A134028() {
    super(0, new A001477(), n -> BalancedTernaryCode.decode(Functions.REVERSE.z(3, BalancedTernaryCode.encode(n))));
  }
}
