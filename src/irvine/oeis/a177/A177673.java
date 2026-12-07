package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177673 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, up, down, up, down, down.
 * @author Gregory Morse
 */
public class A177673 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177673() {
    super(1, 4, "++-+--");
  }
}
