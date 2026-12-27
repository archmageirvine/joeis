package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000037;
import irvine.oeis.a003.A003285;

/**
 * A087643 Nonsquare positive integers n such that the fundamental unit of quadratic field Q(sqrt(n)) has norm 1.
 * @author Gregory Morse
 */
public class A087643 extends FilterSequence {

  /** Construct the sequence. */
  public A087643() {
    this(new A003285());
  }

  private A087643(final A003285 period) {
    super(3, new A000037(), n -> period.a(Functions.CORE.z(n)).isEven());
  }
}
