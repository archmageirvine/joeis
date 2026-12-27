package irvine.oeis.a129;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A129677 Inverse permutation to A129676.
 * @author Gregory Morse
 */
public class A129677 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A129677() {
    super(1, new A129676());
  }
}
