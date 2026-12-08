package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177670 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, up, up, up, up.
 * @author Gregory Morse
 */
public class A177670 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177670() {
    super(0, 4, "+-++++");
  }
}
