package irvine.oeis.a368;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A368428 Inverse permutation to A368427.
 * @author Gregory Morse
 */
public class A368428 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A368428() {
    super(1, new A368427());
  }
}
