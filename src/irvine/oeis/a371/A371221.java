package irvine.oeis.a371;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A371221 Inverse permutation to A371220.
 * @author Gregory Morse
 */
public class A371221 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A371221() {
    super(1, new A371220());
  }
}
