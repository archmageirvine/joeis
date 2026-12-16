package irvine.oeis.a214;

import irvine.oeis.CylinderColorings;

/**
 * A214191 Number of 0..6 colorings of a 4X(n+1) array circular in the n+1 direction with new values 0..6 introduced in row major order.
 * @author Gregory Morse
 */
public class A214191 extends CylinderColorings {

  /** Construct the sequence. */
  public A214191() {
    super(7, 4, true);
  }
}
