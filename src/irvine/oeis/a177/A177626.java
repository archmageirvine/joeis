package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177626 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, down, up, down, up, up.
 * @author Gregory Morse
 */
public class A177626 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177626() {
    super(1, 3, "+-+-++");
  }
}
