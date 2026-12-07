package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177562 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, up, up.
 * @author Gregory Morse
 */
public class A177562 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177562() {
    super(1, 2, "+-++");
  }
}
