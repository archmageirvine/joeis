package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177660 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, down, down, up, up.
 * @author Gregory Morse
 */
public class A177660 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177660() {
    super(1, 4, "+---++");
  }
}
