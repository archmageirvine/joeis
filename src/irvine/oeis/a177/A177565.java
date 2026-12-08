package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177565 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, down, down, down.
 * @author Gregory Morse
 */
public class A177565 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177565() {
    super(1, 2, "+----");
  }
}
