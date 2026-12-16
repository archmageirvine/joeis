package irvine.oeis.a214;

import irvine.oeis.CylinderColorings;

/**
 * A214245 Number of 0..7 colorings of a 7X(n+1) array circular in the n+1 direction with new values 0..7 introduced in row major order.
 * @author Gregory Morse
 */
public class A214245 extends CylinderColorings {

  /** Construct the sequence. */
  public A214245() {
    super(8, 7, true);
  }
}
