package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177621 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, down, down, up, down, up.
 * @author Gregory Morse
 */
public class A177621 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177621() {
    super(1, 3, "+--+-+");
  }
}
