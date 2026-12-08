package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177597 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, down, down.
 * @author Gregory Morse
 */
public class A177597 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177597() {
    super(1, 3, "+--");
  }
}
