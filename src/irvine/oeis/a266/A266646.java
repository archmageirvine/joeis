package irvine.oeis.a266;

import irvine.oeis.a003.A003961;
import irvine.oeis.a250.A250470;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A266646 Permutation of natural numbers: a(n) = A250470(A003961(n)).
 * @author Gregory Morse
 */
public class A266646 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A266646() {
    super(1, new A003961(), new A250470()::a);
  }
}
