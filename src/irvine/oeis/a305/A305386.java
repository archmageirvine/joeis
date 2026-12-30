package irvine.oeis.a305;

import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a140.A140101;

/**
 * A305386 Indicator function of A140101.
 * @author Gregory Morse
 */
public class A305386 extends CharacteristicFunction {

  /** Construct the sequence. */
  public A305386() {
    super(1, new A140101().skip());
  }
}
