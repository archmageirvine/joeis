package irvine.oeis.a371;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A371960 Inverse permutation to A371959.
 * @author Gregory Morse
 */
public class A371960 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A371960() {
    super(0, new A371959());
  }
}
