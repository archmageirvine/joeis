package irvine.oeis.a371;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A371975 Inverse permutation to A371974.
 * @author Gregory Morse
 */
public class A371975 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A371975() {
    super(0, new A371974());
  }
}
