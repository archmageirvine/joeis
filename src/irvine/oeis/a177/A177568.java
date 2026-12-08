package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177568 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, down, up, up.
 * @author Gregory Morse
 */
public class A177568 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177568() {
    super(1, 2, "+--++");
  }
}
