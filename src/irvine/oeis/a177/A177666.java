package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177666 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, up, down, up, down.
 * @author Gregory Morse
 */
public class A177666 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177666() {
    super(1, 4, "+-+-+-");
  }
}
