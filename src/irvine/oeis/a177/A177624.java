package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177624 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, down, up, down, down, down.
 * @author Gregory Morse
 */
public class A177624 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177624() {
    super(1, 3, "+-+---");
  }
}
