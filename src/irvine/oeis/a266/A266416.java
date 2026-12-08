package irvine.oeis.a266;

import irvine.oeis.a064.A064989;
import irvine.oeis.a250.A250469;
import irvine.oeis.a263.A263273;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A266416 Permutation of natural numbers: a(n) = A064989(A263273(A250469(n))).
 * @author Gregory Morse
 */
public class A266416 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A266416() {
    this(new A263273(), new A064989());
  }

  private A266416(final A263273 middle, final A064989 end) {
    super(new A250469(), n -> end.a(middle.a(n)));
  }
}
