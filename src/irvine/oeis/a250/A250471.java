package irvine.oeis.a250;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A250471 Permutation of natural numbers: a(n) = (A250469(n) + 1) / 2.
 * @author Gregory Morse
 */
public class A250471 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A250471() {
    super(1, new A250469(), n -> n.add(1).divide2());
  }
}
