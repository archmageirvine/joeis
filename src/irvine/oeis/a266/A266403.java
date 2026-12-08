package irvine.oeis.a266;

import irvine.oeis.a250.A250469;
import irvine.oeis.a250.A250470;
import irvine.oeis.a263.A263273;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A266403 Self-inverse permutation of natural numbers: a(n) = A250470(A263273(A250469(n))).
 * @author Gregory Morse
 */
public class A266403 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A266403() {
    this(new A263273(), new A250470());
  }

  private A266403(final A263273 middle, final A250470 end) {
    super(new A250469(), n -> end.a(middle.a(n)));
  }
}
