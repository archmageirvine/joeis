package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177642 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, down, up.
 * @author Gregory Morse
 */
public class A177642 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177642() {
    super(1, 4, "+--+");
  }
}
