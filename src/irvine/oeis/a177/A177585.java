package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177585 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, up, down, up, up.
 * @author Gregory Morse
 */
public class A177585 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177585() {
    super(1, 2, "+-+-++");
  }
}
