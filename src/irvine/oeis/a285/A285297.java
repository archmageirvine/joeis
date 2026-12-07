package irvine.oeis.a285;

import irvine.oeis.InverseSequence;

/**
 * A285297 Inverse permutation to A285296.
 * @author Gregory Morse
 */
public class A285297 extends InverseSequence {

  /** Construct the sequence. */
  public A285297() {
    super(1, 1, new A285296());
  }
}
