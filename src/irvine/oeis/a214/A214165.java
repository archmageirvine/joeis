package irvine.oeis.a214;

import irvine.oeis.CylinderColorings;

/**
 * A214165 Number of 0..5 colorings of an nX8 array circular in the 8 direction with new values 0..5 introduced in row major order.
 * @author Gregory Morse
 */
public class A214165 extends CylinderColorings {

  /** Construct the sequence. */
  public A214165() {
    super(6, 8, false);
  }
}
