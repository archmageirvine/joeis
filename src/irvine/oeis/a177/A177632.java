package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177632 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, up, down, up, down, down.
 * @author Gregory Morse
 */
public class A177632 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177632() {
    super(1, 3, "++-+--");
  }
}
