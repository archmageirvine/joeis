package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177589 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, up, down, down, down, down.
 * @author Gregory Morse
 */
public class A177589 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177589() {
    super(1, 2, "++----");
  }
}
