package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177602 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, down, up, down.
 * @author Gregory Morse
 */
public class A177602 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177602() {
    super(1, 3, "+-+-");
  }
}
