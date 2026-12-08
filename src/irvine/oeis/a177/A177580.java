package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177580 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, down, up, down, up.
 * @author Gregory Morse
 */
public class A177580 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177580() {
    super(1, 2, "+--+-+");
  }
}
