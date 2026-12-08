package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177554 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down.
 * @author Gregory Morse
 */
public class A177554 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177554() {
    super(1, 2, "+-");
  }
}
