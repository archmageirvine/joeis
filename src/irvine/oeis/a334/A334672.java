package irvine.oeis.a334;

import irvine.oeis.a338.A338500;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A334672 Inverse permutation to A338500.
 * @author Gregory Morse
 */
public class A334672 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A334672() {
    super(0, new A338500());
  }
}
