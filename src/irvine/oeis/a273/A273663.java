package irvine.oeis.a273;

import irvine.oeis.CharacteristicFunction;
import irvine.oeis.PartialSumSequence;

/**
 * A273663
 * @author Gregory Morse
 */
public class A273663 extends PartialSumSequence {

  /** Construct the sequence. */
  public A273663() {
    super(1, new CharacteristicFunction(1, new A273670().skip(1)));
  }
}
