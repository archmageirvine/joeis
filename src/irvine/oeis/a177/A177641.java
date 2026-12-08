package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177641 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, down, down.
 * @author Gregory Morse
 */
public class A177641 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177641() {
    super(1, 4, "+---");
  }
}
