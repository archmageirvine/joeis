package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177608 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, down, down, up, down.
 * @author Gregory Morse
 */
public class A177608 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177608() {
    super(1, 3, "+--+-");
  }
}
