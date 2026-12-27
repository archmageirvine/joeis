package irvine.oeis.a370;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A370728 Inverse permutation of A370727.
 * @author Gregory Morse
 */
public class A370728 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A370728() {
    super(1, new A370727());
  }
}
