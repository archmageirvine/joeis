package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177631 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, up, down, down, up, up.
 * @author Gregory Morse
 */
public class A177631 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177631() {
    super(1, 3, "++--++");
  }
}
