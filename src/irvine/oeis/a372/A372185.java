package irvine.oeis.a372;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A372185 Inverse permutation to A372144.
 * @author Gregory Morse
 */
public class A372185 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A372185() {
    super(1, new A372144());
  }
}
