package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177601 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, down, down, up.
 * @author Gregory Morse
 */
public class A177601 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177601() {
    super(1, 3, "+--+");
  }
}
