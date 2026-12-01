package irvine.oeis.a338;

import irvine.oeis.InverseSequence;

/**
 * A338253 Inverse permutation to A338251.
 * @author Gregory Morse
 */
public class A338253 extends InverseSequence {

  /** Construct the sequence. */
  public A338253() {
    super(0, 0, new A338251());
  }
}
