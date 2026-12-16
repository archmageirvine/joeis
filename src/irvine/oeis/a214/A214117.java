package irvine.oeis.a214;

import irvine.oeis.CylinderColorings;

/**
 * A214117 Number of 0..3 colorings of a 6 X (n+1) array circular in the n+1 direction with new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A214117 extends CylinderColorings {

  /** Construct the sequence. */
  public A214117() {
    super(4, 6, true);
  }
}
