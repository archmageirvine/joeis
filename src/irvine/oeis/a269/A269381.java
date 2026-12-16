package irvine.oeis.a269;

import irvine.oeis.CharacteristicFunction;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a233.A233271;

/**
 * A269381 Least monotonic left inverse of A233271.
 * @author Gregory Morse
 */
public class A269381 extends PartialSumSequence {

  /** Construct the sequence. */
  public A269381() {
    super(0, new CharacteristicFunction(0, new A233271().skip(1)));
  }
}
