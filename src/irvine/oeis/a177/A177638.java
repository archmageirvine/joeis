package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177638 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, down.
 * @author Gregory Morse
 */
public class A177638 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177638() {
    super(1, 4, "+--");
  }
}
