package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177566 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, down, down, up.
 * @author Gregory Morse
 */
public class A177566 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177566() {
    super(1, 2, "+---+");
  }
}
