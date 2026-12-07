package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177659 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, down, down, up, down.
 * @author Gregory Morse
 */
public class A177659 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177659() {
    super(1, 4, "+---+-");
  }
}
