package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177604 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, up, down, down.
 * @author Gregory Morse
 */
public class A177604 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177604() {
    super(1, 3, "++--");
  }
}
