package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177661 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, down, up, down, down.
 * @author Gregory Morse
 */
public class A177661 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177661() {
    super(1, 4, "+--+--");
  }
}
