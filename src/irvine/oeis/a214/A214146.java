package irvine.oeis.a214;

import irvine.oeis.CylinderColorings;

/**
 * A214146 Number of 0..4 colorings of a 5X(n+1) array circular in the n+1 direction with new values 0..4 introduced in row major order.
 * @author Gregory Morse
 */
public class A214146 extends CylinderColorings {

  /** Construct the sequence. */
  public A214146() {
    super(5, 5, true);
  }
}
