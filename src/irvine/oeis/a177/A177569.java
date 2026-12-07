package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177569 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, up, down, down.
 * @author Gregory Morse
 */
public class A177569 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177569() {
    super(1, 2, "+-+--");
  }
}
