package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177628 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, down, up, up, down, up.
 * @author Gregory Morse
 */
public class A177628 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177628() {
    super(1, 3, "+-++-+");
  }
}
