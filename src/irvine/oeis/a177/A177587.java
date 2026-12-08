package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177587 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, up, up, down, up.
 * @author Gregory Morse
 */
public class A177587 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177587() {
    super(1, 2, "+-++-+");
  }
}
