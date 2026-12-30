package irvine.oeis.a305;

import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a140.A140100;

/**
 * A305385 Indicator function of A140100.
 * @author Gregory Morse
 */
public class A305385 extends CharacteristicFunction {

  /** Construct the sequence. */
  public A305385() {
    super(1, new A140100());
  }
}
