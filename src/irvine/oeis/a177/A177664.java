package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177664 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, down, up, up, up.
 * @author Gregory Morse
 */
public class A177664 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177664() {
    super(1, 4, "+--+++");
  }
}
