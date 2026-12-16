package irvine.oeis.a269;

import irvine.oeis.CharacteristicFunction;
import irvine.oeis.PartialSumSequence;

/**
 * A269169 The least monotonic left inverse for A269164.
 * @author Gregory Morse
 */
public class A269169 extends PartialSumSequence {

  /** Construct the sequence. */
  public A269169() {
    super(1, new CharacteristicFunction(1, new A269164()));
  }
}
