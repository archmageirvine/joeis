package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177637 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, up.
 * @author Gregory Morse
 */
public class A177637 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177637() {
    super(0, 4, "++");
  }
}
