package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177576 Number of permutations of 2 copies of 1..n avoiding adjacent step pattern up, down, down, down, down, up.
 * @author Gregory Morse
 */
public class A177576 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177576() {
    super(1, 2, "+----+");
  }
}
