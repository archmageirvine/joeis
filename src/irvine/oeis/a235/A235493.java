package irvine.oeis.a235;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A235493 Permutation of natural numbers: a(n) = A235201(A235489(n)).
 * @author Gregory Morse
 */
public class A235493 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A235493() {
    super(0, new A235489(), new A235201()::a);
  }
}
