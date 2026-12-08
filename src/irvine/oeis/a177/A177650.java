package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177650 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, down, up, up.
 * @author Gregory Morse
 */
public class A177650 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177650() {
    super(1, 4, "+--++");
  }
}
