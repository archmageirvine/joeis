package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177581 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, down, up, up, down.
 * @author Gregory Morse
 */
public class A177581 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177581() {
    super(1, 2, "+--++-");
  }
}
