package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177676 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, up, up, up, up, up.
 * @author Gregory Morse
 */
public class A177676 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177676() {
    super(0, 4, "++++++");
  }
}
