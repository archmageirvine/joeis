package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177614 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, up, down, up, up.
 * @author Gregory Morse
 */
public class A177614 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177614() {
    super(1, 3, "++-++");
  }
}
