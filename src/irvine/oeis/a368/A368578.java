package irvine.oeis.a368;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A368578 Inverse permutation to A368577.
 * @author Gregory Morse
 */
public class A368578 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A368578() {
    super(0, new A368577());
  }
}
