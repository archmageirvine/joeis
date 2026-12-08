package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177657 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, down, down, down, down.
 * down.
 * @author Gregory Morse
 */
public class A177657 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177657() {
    super(0, 4, "+-----");
  }
}
