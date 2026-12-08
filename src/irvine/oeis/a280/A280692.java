package irvine.oeis.a280;

import irvine.oeis.a003.A003961;
import irvine.oeis.a250.A250469;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A280692 a(n) = A003961(n) - A250469(n).
 * @author Gregory Morse
 */
public class A280692 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A280692() {
    this(new A003961());
  }

  private A280692(final A003961 ordinary) {
    super(new A250469(), (n, v) -> ordinary.a(n).subtract(v));
  }
}
