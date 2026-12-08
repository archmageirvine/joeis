package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177663 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, down, up, up, down.
 * @author Gregory Morse
 */
public class A177663 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177663() {
    super(1, 4, "+--++-");
  }
}
