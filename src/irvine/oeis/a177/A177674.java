package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177674 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, up, down, up, up, up.
 * @author Gregory Morse
 */
public class A177674 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177674() {
    super(1, 4, "++-+++");
  }
}
