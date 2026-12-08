package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177654 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, up, down, down, down.
 * @author Gregory Morse
 */
public class A177654 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177654() {
    super(1, 4, "++---");
  }
}
