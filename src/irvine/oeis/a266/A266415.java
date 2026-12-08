package irvine.oeis.a266;

import irvine.oeis.a003.A003961;
import irvine.oeis.a250.A250470;
import irvine.oeis.a263.A263273;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A266415 Permutation of natural numbers: a(n) = A250470(A263273(A003961(n))).
 * @author Gregory Morse
 */
public class A266415 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A266415() {
    this(new A263273(), new A250470());
  }

  private A266415(final A263273 middle, final A250470 end) {
    super(new A003961(), n -> end.a(middle.a(n)));
  }
}
