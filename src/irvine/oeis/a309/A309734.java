package irvine.oeis.a309;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A309734 Inverse permutation to A309668.
 * @author Gregory Morse
 */
public class A309734 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A309734() {
    super(1, new A309668());
  }
}
