package irvine.oeis.a214;

import irvine.oeis.CylinderColorings;

/**
 * A214244 Number of 0..7 colorings of a 6X(n+1) array circular in the n+1 direction with new values 0..7 introduced in row major order.
 * @author Gregory Morse
 */
public class A214244 extends CylinderColorings {

  /** Construct the sequence. */
  public A214244() {
    super(8, 6, true);
  }
}
