package irvine.oeis.a395;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A395507 Inverse permutation to A395506.
 * @author Gregory Morse
 */
public class A395507 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A395507() {
    super(1, new A395506());
  }
}
