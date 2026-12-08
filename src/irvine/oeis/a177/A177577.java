package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177577 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, down, down, up, down.
 * @author Gregory Morse
 */
public class A177577 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177577() {
    super(1, 2, "+---+-");
  }
}
