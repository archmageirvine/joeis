package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177668 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, up, up, down, down.
 * @author Gregory Morse
 */
public class A177668 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177668() {
    super(1, 4, "+-++--");
  }
}
