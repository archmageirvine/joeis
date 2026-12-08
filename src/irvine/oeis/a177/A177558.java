package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177558 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, up, up.
 * @author Gregory Morse
 */
public class A177558 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177558() {
    super(0, 2, "+++");
  }
}
