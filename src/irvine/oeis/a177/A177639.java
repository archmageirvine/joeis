package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177639 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, up.
 * @author Gregory Morse
 */
public class A177639 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177639() {
    super(1, 4, "+-+");
  }
}
