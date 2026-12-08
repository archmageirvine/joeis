package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177590 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, up, down, down, up, up.
 * @author Gregory Morse
 */
public class A177590 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177590() {
    super(1, 2, "++--++");
  }
}
