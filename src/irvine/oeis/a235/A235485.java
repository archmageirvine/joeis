package irvine.oeis.a235;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A235485 Permutation of natural numbers: a(n) = A235201(A235487(n)).
 * @author Gregory Morse
 */
public class A235485 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A235485() {
    super(0, new A235487(), new A235201()::a);
  }
}
