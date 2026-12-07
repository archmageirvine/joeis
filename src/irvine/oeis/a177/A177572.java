package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177572 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, up, down, down, down.
 * @author Gregory Morse
 */
public class A177572 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177572() {
    super(1, 2, "++---");
  }
}
