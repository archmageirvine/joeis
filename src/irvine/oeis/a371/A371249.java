package irvine.oeis.a371;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A371249 Inverse permutation to A371248.
 * @author Gregory Morse
 */
public class A371249 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A371249() {
    super(1, new A371248());
  }
}
