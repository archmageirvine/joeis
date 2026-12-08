package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177610 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, down, up, down, down.
 * @author Gregory Morse
 */
public class A177610 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177610() {
    super(1, 3, "+-+--");
  }
}
