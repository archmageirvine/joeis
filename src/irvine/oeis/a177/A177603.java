package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177603 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, down, up, up.
 * @author Gregory Morse
 */
public class A177603 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177603() {
    super(1, 3, "+-++");
  }
}
