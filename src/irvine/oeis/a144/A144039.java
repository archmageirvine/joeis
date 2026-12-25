package irvine.oeis.a144;

import irvine.oeis.transform.IteratedEulerShift;

/**
 * A144039 Shifts left when Euler transform applied 7 times.
 * @author Gregory Morse
 */
public class A144039 extends IteratedEulerShift {

  /** Construct the sequence. */
  public A144039() {
    super(7);
  }
}
