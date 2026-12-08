package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177578 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, down, down, up, up.
 * @author Gregory Morse
 */
public class A177578 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177578() {
    super(1, 2, "+---++");
  }
}
