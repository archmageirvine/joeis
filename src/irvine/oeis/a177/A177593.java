package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177593 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, up, up, down, down, down.
 * @author Gregory Morse
 */
public class A177593 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177593() {
    super(1, 2, "+++---");
  }
}
