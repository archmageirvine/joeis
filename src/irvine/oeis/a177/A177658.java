package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177658 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, down, down, down, up.
 * @author Gregory Morse
 */
public class A177658 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177658() {
    super(0, 4, "+----+");
  }
}
