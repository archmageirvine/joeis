package irvine.oeis.a211;

import irvine.oeis.FiniteSequence;

/**
 * A211138 A set of eleven distinct odd numbers, not all of the form 3^alpha 5^beta 7^gamma, whose reciprocals sum to 1.
 * @author Georg Fischer
 */
public class A211138 extends FiniteSequence {

  /** Construct the sequence. */
  public A211138() {
    super(1, FINITE, 3, 5, 7, 9, 11, 19, 33, 45, 75, 385, 1425);
  }
}
