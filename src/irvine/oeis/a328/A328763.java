package irvine.oeis.a328;

import irvine.oeis.a276.A276086;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A328763 a(n) = A328613(A276086(n)).
 * @author Gregory Morse
 */
public class A328763 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A328763() {
    super(0, new A276086(), n -> A328612.product(n, true));
  }
}
