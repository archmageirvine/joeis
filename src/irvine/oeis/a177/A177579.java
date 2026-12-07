package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177579 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, down, up, down, down.
 * @author Gregory Morse
 */
public class A177579 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177579() {
    super(1, 2, "+--+--");
  }
}
