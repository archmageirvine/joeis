package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177655 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, up, down, up, up.
 * @author Gregory Morse
 */
public class A177655 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177655() {
    super(1, 4, "++-++");
  }
}
