package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177675 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, up, up, down, down, down.
 * @author Gregory Morse
 */
public class A177675 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177675() {
    super(1, 4, "+++---");
  }
}
