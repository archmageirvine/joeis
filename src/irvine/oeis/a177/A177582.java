package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177582 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, down, up, up, up.
 * @author Gregory Morse
 */
public class A177582 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177582() {
    super(1, 2, "+--+++");
  }
}
