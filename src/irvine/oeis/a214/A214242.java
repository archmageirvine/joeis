package irvine.oeis.a214;

import irvine.oeis.CylinderColorings;

/**
 * A214242 Number of 0..7 colorings of a 4X(n+1) array circular in the n+1 direction with new values 0..7 introduced in row major order.
 * @author Gregory Morse
 */
public class A214242 extends CylinderColorings {

  /** Construct the sequence. */
  public A214242() {
    super(8, 4, true);
  }
}
