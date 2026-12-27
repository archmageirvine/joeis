package irvine.oeis.a370;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A370791 Inverse permutation of A370790.
 * @author Gregory Morse
 */
public class A370791 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A370791() {
    super(0, new A370790());
  }
}
