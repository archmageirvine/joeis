package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177613 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, up, down, down, down.
 * @author Gregory Morse
 */
public class A177613 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177613() {
    super(1, 3, "++---");
  }
}
