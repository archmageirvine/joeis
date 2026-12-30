package irvine.oeis.a371;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A371215 Inverse permutation to A371214.
 * @author Gregory Morse
 */
public class A371215 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A371215() {
    super(0, new A371214());
  }
}
