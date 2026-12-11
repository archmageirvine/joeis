package irvine.oeis.a163;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A163329 Inverse permutation to A163328.
 * @author Gregory Morse
 */
public class A163329 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A163329() {
    super(0, new A163328());
  }
}
