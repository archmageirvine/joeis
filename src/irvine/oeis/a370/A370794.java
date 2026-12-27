package irvine.oeis.a370;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A370794 Inverse permutation to A370793.
 * @author Gregory Morse
 */
public class A370794 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A370794() {
    super(0, new A370793());
  }
}
