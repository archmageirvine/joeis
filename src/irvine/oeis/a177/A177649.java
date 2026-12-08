package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177649 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, down, up, down.
 * @author Gregory Morse
 */
public class A177649 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177649() {
    super(1, 4, "+--+-");
  }
}
