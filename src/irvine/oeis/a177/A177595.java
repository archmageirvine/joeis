package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177595 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, down.
 * @author Gregory Morse
 */
public class A177595 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177595() {
    super(1, 3, "+-");
  }
}
