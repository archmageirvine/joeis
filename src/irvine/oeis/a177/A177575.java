package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177575 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, down, down, down, down.
 * down.
 * @author Gregory Morse
 */
public class A177575 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177575() {
    super(1, 2, "+-----");
  }
}
