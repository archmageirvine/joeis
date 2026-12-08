package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177627 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, down, up, up, down, down.
 * @author Gregory Morse
 */
public class A177627 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177627() {
    super(1, 3, "+-++--");
  }
}
