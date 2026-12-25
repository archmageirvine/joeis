package irvine.oeis.a144;

import irvine.oeis.transform.IteratedEulerShift;

/**
 * A144036 Shifts left when Euler transform applied 4 times.
 * @author Gregory Morse
 */
public class A144036 extends IteratedEulerShift {

  /** Construct the sequence. */
  public A144036() {
    super(4);
  }
}
