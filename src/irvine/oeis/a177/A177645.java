package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177645 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, up, down, down.
 * @author Gregory Morse
 */
public class A177645 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177645() {
    super(1, 4, "++--");
  }
}
