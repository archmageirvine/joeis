package irvine.oeis.a144;

import irvine.oeis.transform.IteratedEulerShift;

/**
 * A144037 Shifts left when Euler transform applied 5 times.
 * @author Gregory Morse
 */
public class A144037 extends IteratedEulerShift {

  /** Construct the sequence. */
  public A144037() {
    super(5);
  }
}
