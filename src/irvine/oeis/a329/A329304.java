package irvine.oeis.a329;

import irvine.oeis.recur.HolonomicRecurrence;

/**
 * A329304 Numerators of convergents to A309930, the constant whose continued fraction representation consists of the cubes, [0; 1, 8, 27, 64, ...].
 * @author Gregory Morse
 */
public class A329304 extends HolonomicRecurrence {

  /** Construct the sequence. */
  public A329304() {
    super(0, "[[0],[-1],[0,0,0,-1],[1]]", "[0,1]");
  }
}
