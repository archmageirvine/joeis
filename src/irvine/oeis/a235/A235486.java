package irvine.oeis.a235;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A235486 Permutation of natural numbers: a(n) = A235487(A235201(n)).
 * @author Gregory Morse
 */
public class A235486 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A235486() {
    super(0, new A235201(), new A235487()::a);
  }
}
