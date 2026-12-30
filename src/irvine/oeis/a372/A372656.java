package irvine.oeis.a372;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A372656 Inverse permutation to A372655.
 * @author Gregory Morse
 */
public class A372656 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A372656() {
    super(0, new A372655());
  }
}
