package irvine.oeis.a214;

import irvine.oeis.CylinderColorings;

/**
 * A214193 Number of 0..6 colorings of a 6X(n+1) array circular in the n+1 direction with new values 0..6 introduced in row major order.
 * @author Gregory Morse
 */
public class A214193 extends CylinderColorings {

  /** Construct the sequence. */
  public A214193() {
    super(7, 6, true);
  }
}
