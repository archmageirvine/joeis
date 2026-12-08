package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177636 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down.
 * @author Gregory Morse
 */
public class A177636 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177636() {
    super(1, 4, "+-");
  }
}
