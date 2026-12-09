package irvine.oeis.a186;

import irvine.oeis.MonotoneSquareSumStrip;

/**
 * A186626 Number of (n+2)X3 0..3 arrays with 3X3 subblock sums nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A186626 extends MonotoneSquareSumStrip {

  /** Construct the sequence. */
  public A186626() {
    super(1, 3, 3, 4);
  }
}
