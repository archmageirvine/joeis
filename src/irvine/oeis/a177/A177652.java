package irvine.oeis.a177;

import irvine.oeis.MultisetStepAvoidance;

/**
 * A177652 Number of permutations of 4 copies of 1..n avoiding adjacent step pattern up, down, up, down, up.
 * @author Gregory Morse
 */
public class A177652 extends MultisetStepAvoidance {

  /** Construct the sequence. */
  public A177652() {
    super(1, 4, "+-+-+");
  }
}
