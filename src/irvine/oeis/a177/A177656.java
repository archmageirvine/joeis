package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177656 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, up, up, up, up.
 * @author Gregory Morse
 */
public class A177656 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177656() {
    super(0, 4, "+++++");
  }
}
