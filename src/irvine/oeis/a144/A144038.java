package irvine.oeis.a144;

import irvine.oeis.transform.IteratedEulerShift;

/**
 * A144038 Shifts left when Euler transform applied 6 times.
 * @author Gregory Morse
 */
public class A144038 extends IteratedEulerShift {

  /** Construct the sequence. */
  public A144038() {
    super(6);
  }
}
