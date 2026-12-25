package irvine.oeis.a305;

import irvine.oeis.transform.IteratedEulerShift;

/**
 * A305727 Shifts left when Euler transform applied 10 times.
 * @author Gregory Morse
 */
public class A305727 extends IteratedEulerShift {

  /** Construct the sequence. */
  public A305727() {
    super(10);
  }
}
