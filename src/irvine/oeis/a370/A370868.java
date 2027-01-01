package irvine.oeis.a370;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A370868 Inverse permutation to A370843.
 * @author Gregory Morse
 */
public class A370868 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A370868() {
    super(1, new A370843());
  }
}
