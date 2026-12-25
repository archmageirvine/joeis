package irvine.oeis.a144;

import irvine.oeis.transform.IteratedEulerShift;

/**
 * A144040 Shifts left when Euler transform applied 8 times.
 * @author Gregory Morse
 */
public class A144040 extends IteratedEulerShift {

  /** Construct the sequence. */
  public A144040() {
    super(8);
  }
}
