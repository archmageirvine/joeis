package irvine.oeis.a266;

import irvine.oeis.a064.A064989;
import irvine.oeis.a250.A250469;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A266645 Permutation of natural numbers: a(n) = A064989(A250469(n)).
 * @author Gregory Morse
 */
public class A266645 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A266645() {
    super(1, new A250469(), new A064989()::a);
  }
}
