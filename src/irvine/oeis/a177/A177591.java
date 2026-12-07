package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177591 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, up, down, up, down, down.
 * @author Gregory Morse
 */
public class A177591 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177591() {
    super(1, 2, "++-+--");
  }
}
