package irvine.oeis.a214;

import irvine.oeis.CylinderColorings;

/**
 * A214148 Number of 0..4 colorings of a 7X(n+1) array circular in the n+1 direction with new values 0..4 introduced in row major order.
 * @author Gregory Morse
 */
public class A214148 extends CylinderColorings {

  /** Construct the sequence. */
  public A214148() {
    super(5, 7, true);
  }
}
