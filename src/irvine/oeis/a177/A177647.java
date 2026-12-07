package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177647 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, down, down, down.
 * @author Gregory Morse
 */
public class A177647 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177647() {
    super(0, 4, "+----");
  }
}
