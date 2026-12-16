package irvine.oeis.a214;

import irvine.oeis.CylinderColorings;

/**
 * A214171 Number of 0..5 colorings of a 5 X (n+1) array circular in the n+1 direction with new values 0..5 introduced in row major order.
 * @author Gregory Morse
 */
public class A214171 extends CylinderColorings {

  /** Construct the sequence. */
  public A214171() {
    super(6, 5, true);
  }
}
