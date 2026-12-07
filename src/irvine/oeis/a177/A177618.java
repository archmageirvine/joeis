package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177618 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, down, down, down, up, down.
 * @author Gregory Morse
 */
public class A177618 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177618() {
    super(1, 3, "+---+-");
  }
}
