package irvine.oeis.a273;

import irvine.oeis.CharacteristicFunction;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a256.A256450;

/**
 * A273662
 * @author Gregory Morse
 */
public class A273662 extends PartialSumSequence {

  /** Construct the sequence. */
  public A273662() {
    super(1, new CharacteristicFunction(1, new A256450().skip(1)));
  }
}
