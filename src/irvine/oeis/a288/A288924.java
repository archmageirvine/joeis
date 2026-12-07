package irvine.oeis.a288;

import irvine.oeis.InverseSequence;

/**
 * A288924 Inverse permutation to A288923.
 * @author Gregory Morse
 */
public class A288924 extends InverseSequence {

  /** Construct the sequence. */
  public A288924() {
    super(1, 1, new A288923());
  }
}
