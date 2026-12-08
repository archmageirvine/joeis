package irvine.oeis.a253;

import irvine.oeis.a250.A250469;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A253886 Permutation of even numbers: a(n) = A250469(n+1) - 1.
 * @author Gregory Morse
 */
public class A253886 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A253886() {
    super(0, new A250469(), n -> n.subtract(1));
  }
}
