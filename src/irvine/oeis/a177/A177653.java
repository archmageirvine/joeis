package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177653 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, up, up, up.
 * @author Gregory Morse
 */
public class A177653 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177653() {
    super(1, 4, "+-+++");
  }
}
