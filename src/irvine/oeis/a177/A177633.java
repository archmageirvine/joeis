package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177633 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, up, down, up, up, up.
 * @author Gregory Morse
 */
public class A177633 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177633() {
    super(1, 3, "++-+++");
  }
}
