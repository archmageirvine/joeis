package irvine.oeis.a266;

import irvine.oeis.a030.A030101;
import irvine.oeis.a250.A250469;
import irvine.oeis.a250.A250470;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A266404 Self-inverse permutation of natural numbers: a(n) = A250470(A030101(A250469(n))).
 * @author Gregory Morse
 */
public class A266404 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A266404() {
    this(new A030101(), new A250470());
  }

  private A266404(final A030101 middle, final A250470 end) {
    super(new A250469(), n -> end.a(middle.a(n)));
  }
}
