package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177607 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, down, down, down, up.
 * @author Gregory Morse
 */
public class A177607 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177607() {
    super(0, 3, "+---+");
  }
}
