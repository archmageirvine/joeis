package irvine.oeis.a346;

import irvine.oeis.DirectSequence;
import irvine.oeis.a276.A276086;
import irvine.oeis.a328.A328623;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A346233 a(n) = A276086(A328623(n)).
 * @author Gregory Morse
 */
public class A346233 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A346233() {
    super(0, DirectSequence.create(new A276086()), new A328623());
  }
}
