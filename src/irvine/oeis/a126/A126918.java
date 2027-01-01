package irvine.oeis.a126;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A126918 Inverse permutation to sequence A126917.
 * @author Gregory Morse
 */
public class A126918 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A126918() {
    super(1, new A126917());
  }
}
