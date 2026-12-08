package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177606 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, down, down, down, down.
 * @author Gregory Morse
 */
public class A177606 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177606() {
    super(0, 3, "+----");
  }
}
