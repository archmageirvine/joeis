package irvine.oeis.a403;

import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a007.A007949;
import irvine.oeis.a077.A077939;

/**
 * A403492 Exponent of the highest power of 3 dividing A077939(n-1).
 * @author Gregory Morse
 */
public class A403492 extends LambdaSequence {

  /** Construct the sequence. */
  public A403492() {
    this(DirectSequence.create(new A007949()), DirectSequence.create(new A077939()));
  }

  private A403492(final DirectSequence outer, final DirectSequence inner) {
    super(1, n -> outer.a(inner.a(n - 1)));
  }
}
