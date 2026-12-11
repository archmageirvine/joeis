package irvine.oeis.a329;

import irvine.oeis.recur.HolonomicRecurrence;

/**
 * A329305 Denominators of convergents to A309930, the constant whose continued fraction representation consists of the cubes, [0; 1, 8, 27, 64, ...].
 * @author Gregory Morse
 */
public class A329305 extends HolonomicRecurrence {

  /** Construct the sequence. */
  public A329305() {
    super(0, "[[0],[-1],[0,0,0,-1],[1]]", "[1,1]");
  }
}
