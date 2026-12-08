package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177560 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, down, up.
 * @author Gregory Morse
 */
public class A177560 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177560() {
    super(1, 2, "+--+");
  }
}
