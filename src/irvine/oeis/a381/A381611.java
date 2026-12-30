package irvine.oeis.a381;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A381611 Inverse permutation to A381610.
 * @author Gregory Morse
 */
public class A381611 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A381611() {
    super(0, new A381610());
  }
}
