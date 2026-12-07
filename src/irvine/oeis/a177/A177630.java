package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177630 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, up, down, down, down, down.
 * @author Gregory Morse
 */
public class A177630 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177630() {
    super(0, 3, "++----");
  }
}
