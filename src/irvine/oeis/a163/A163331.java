package irvine.oeis.a163;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A163331 Inverse permutation to A163330.
 * @author Gregory Morse
 */
public class A163331 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A163331() {
    super(0, new A163330());
  }
}
