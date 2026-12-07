package irvine.oeis.a303;

import irvine.oeis.InverseSequence;

/**
 * A303768 Inverse permutation to A303767.
 * @author Gregory Morse
 */
public class A303768 extends InverseSequence {

  /** Construct the sequence. */
  public A303768() {
    super(0, 0, new A303767());
  }
}
