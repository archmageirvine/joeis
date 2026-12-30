package irvine.oeis.a235;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A235494 Permutation of natural numbers: a(n) = A235489(A235201(n)).
 * @author Gregory Morse
 */
public class A235494 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A235494() {
    super(0, new A235201(), new A235489()::a);
  }
}
