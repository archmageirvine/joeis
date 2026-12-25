package irvine.oeis.a144;

import irvine.oeis.transform.IteratedEulerShift;

/**
 * A144035 Shifts left when Euler transform applied 3 times.
 * @author Gregory Morse
 */
public class A144035 extends IteratedEulerShift {

  /** Construct the sequence. */
  public A144035() {
    super(3);
  }
}
