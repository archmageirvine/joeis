package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177583 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, up, down, down, down.
 * @author Gregory Morse
 */
public class A177583 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177583() {
    super(1, 2, "+-+---");
  }
}
