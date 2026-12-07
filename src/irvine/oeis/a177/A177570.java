package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177570 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, up, down, up.
 * @author Gregory Morse
 */
public class A177570 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177570() {
    super(1, 2, "+-+-+");
  }
}
