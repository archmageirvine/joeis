package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177635 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, up, up, up, up, up.
 * @author Gregory Morse
 */
public class A177635 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177635() {
    super(0, 3, "++++++");
  }
}
