package irvine.oeis.a305;

import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a140.A140102;

/**
 * A305387 Indicator function of A140102.
 * @author Gregory Morse
 */
public class A305387 extends CharacteristicFunction {

  /** Construct the sequence. */
  public A305387() {
    super(1, new A140102().skip());
  }
}
