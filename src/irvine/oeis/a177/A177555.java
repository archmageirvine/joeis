package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177555 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, up.
 * @author Gregory Morse
 */
public class A177555 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177555() {
    super(0, 2, "++");
  }
}
