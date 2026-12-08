package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177651 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, up, down, down.
 * @author Gregory Morse
 */
public class A177651 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177651() {
    super(1, 4, "+-+--");
  }
}
