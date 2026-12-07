package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177643 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, up, down.
 * @author Gregory Morse
 */
public class A177643 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177643() {
    super(1, 4, "+-+-");
  }
}
