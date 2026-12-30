package irvine.oeis.a361;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A361940 Inverse permutation to A361926.
 * @author Gregory Morse
 */
public class A361940 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A361940() {
    super(1, new A361926());
  }
}
