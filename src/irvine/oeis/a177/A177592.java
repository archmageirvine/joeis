package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177592 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, up, down, up, up, up.
 * @author Gregory Morse
 */
public class A177592 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177592() {
    super(1, 2, "++-+++");
  }
}
