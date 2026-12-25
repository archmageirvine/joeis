package irvine.oeis.a144;

import irvine.oeis.transform.IteratedEulerShift;

/**
 * A144041 Shifts left when Euler transform applied 9 times.
 * @author Gregory Morse
 */
public class A144041 extends IteratedEulerShift {

  /** Construct the sequence. */
  public A144041() {
    super(9);
  }
}
