package irvine.oeis.a304;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A304084 Inverse permutation to A304083.
 * @author Gregory Morse
 */
public class A304084 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A304084() {
    super(0, new A304083());
  }
}
