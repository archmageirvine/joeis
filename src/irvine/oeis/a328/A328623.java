package irvine.oeis.a328;

import irvine.oeis.InverseSequence;

/**
 * A328623 Inverse permutation to A328622.
 * @author Gregory Morse
 */
public class A328623 extends InverseSequence {

  /** Construct the sequence. */
  public A328623() {
    super(0, 0, new A328622());
  }
}
