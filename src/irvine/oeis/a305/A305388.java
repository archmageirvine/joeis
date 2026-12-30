package irvine.oeis.a305;

import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a140.A140103;

/**
 * A305388 Indicator function of A140103.
 * @author Gregory Morse
 */
public class A305388 extends CharacteristicFunction {

  /** Construct the sequence. */
  public A305388() {
    super(1, new A140103());
  }
}
