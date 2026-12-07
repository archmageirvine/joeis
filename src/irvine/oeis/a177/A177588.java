package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177588 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, up, up, up, up.
 * @author Gregory Morse
 */
public class A177588 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177588() {
    super(1, 2, "+-++++");
  }
}
