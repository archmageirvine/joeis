package irvine.oeis.a292;

import irvine.oeis.a004.A004166;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A292995 Sum of digits of 3^n (A004166) divided by 9.
 * @author Gregory Morse
 */
public class A292995 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A292995() {
    super(0, new A004166(), n -> n.divide(9));
  }
}
