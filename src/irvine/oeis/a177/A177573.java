package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177573 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, up, down, up, up.
 * @author Gregory Morse
 */
public class A177573 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177573() {
    super(1, 2, "++-++");
  }
}
