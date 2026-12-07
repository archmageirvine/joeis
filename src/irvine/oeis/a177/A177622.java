package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177622 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, down, down, up, up, down.
 * @author Gregory Morse
 */
public class A177622 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177622() {
    super(1, 3, "+--++-");
  }
}
