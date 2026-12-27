package irvine.oeis.a140;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A140264 Inverse permutation to A140263.
 * @author Gregory Morse
 */
public class A140264 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A140264() {
    super(0, new A140263());
  }
}
