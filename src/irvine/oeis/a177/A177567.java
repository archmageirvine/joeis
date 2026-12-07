package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177567 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, down, up, down.
 * @author Gregory Morse
 */
public class A177567 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177567() {
    super(1, 2, "+--+-");
  }
}
