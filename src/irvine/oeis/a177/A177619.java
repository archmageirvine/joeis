package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177619 Number of permutations of 3 copies of 1..n avoiding adjacent step pattern up, down, down, down, up, up.
 * @author Gregory Morse
 */
public class A177619 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177619() {
    super(1, 3, "+---++");
  }
}
