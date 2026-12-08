package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177623 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, down, down, up, up, up.
 * @author Gregory Morse
 */
public class A177623 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177623() {
    super(1, 3, "+--+++");
  }
}
