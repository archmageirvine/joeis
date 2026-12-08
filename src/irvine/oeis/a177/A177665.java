package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177665 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, up, down, down, down.
 * @author Gregory Morse
 */
public class A177665 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177665() {
    super(1, 4, "+-+---");
  }
}
