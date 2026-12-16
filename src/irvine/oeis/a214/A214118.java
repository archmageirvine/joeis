package irvine.oeis.a214;

import irvine.oeis.CylinderColorings;

/**
 * A214118 Number of 0..3 colorings of a 7X(n+1) array circular in the n+1 direction with new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A214118 extends CylinderColorings {

  /** Construct the sequence. */
  public A214118() {
    super(4, 7, true);
  }
}
