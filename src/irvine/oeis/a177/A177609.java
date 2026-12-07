package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177609 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, down, down, up, up.
 * @author Gregory Morse
 */
public class A177609 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177609() {
    super(1, 3, "+--++");
  }
}
