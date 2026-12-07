package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177599 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, up, up.
 * @author Gregory Morse
 */
public class A177599 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177599() {
    super(0, 3, "+++");
  }
}
