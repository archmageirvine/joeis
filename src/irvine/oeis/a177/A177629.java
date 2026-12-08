package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177629 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, down, up, up, up, up.
 * @author Gregory Morse
 */
public class A177629 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177629() {
    super(0, 3, "+-++++");
  }
}
