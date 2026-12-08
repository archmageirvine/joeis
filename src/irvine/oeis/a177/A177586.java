package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177586 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, up, up, down, down.
 * @author Gregory Morse
 */
public class A177586 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177586() {
    super(1, 2, "+-++--");
  }
}
