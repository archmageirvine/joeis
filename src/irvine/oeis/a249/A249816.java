package irvine.oeis.a249;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A249816 Permutation of natural numbers: a(n) = A246275(A055396(n+1), A078898(n+1)).
 * @author Gregory Morse
 */
public class A249816 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A249816() {
    super(1, new A249818().skip(), k -> k.subtract(1));
  }
}
