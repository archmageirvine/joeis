package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177611 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, down, up, down, up.
 * @author Gregory Morse
 */
public class A177611 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177611() {
    super(1, 3, "+-+-+");
  }
}
