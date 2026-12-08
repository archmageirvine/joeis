package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177648 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, down, down, up.
 * @author Gregory Morse
 */
public class A177648 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177648() {
    super(1, 4, "+---+");
  }
}
