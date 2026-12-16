package irvine.oeis.a214;

import irvine.oeis.CylinderColorings;

/**
 * A214106 Number of 0..2 colorings of a 7X(n+1) array circular in the n+1 direction with new values 0..2 introduced in row major order.
 * @author Gregory Morse
 */
public class A214106 extends CylinderColorings {

  /** Construct the sequence. */
  public A214106() {
    super(3, 7, true);
  }
}
