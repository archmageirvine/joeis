package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177561 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, up, down.
 * @author Gregory Morse
 */
public class A177561 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177561() {
    super(1, 2, "+-+-");
  }
}
