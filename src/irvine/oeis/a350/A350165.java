package irvine.oeis.a350;

import irvine.math.group.RealQuadraticClassNumber;
import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003658;

/**
 * A350165 Fundamental discriminants of real quadratic number fields with odd class number &gt; 1 whose fundamental unit has norm -1.
 * @author Gregory Morse
 */
public class A350165 extends FilterSequence {

  /** Construct the sequence. */
  public A350165() {
    super(1, new A003658().skip(), d -> {
      final int n = d.intValueExact();
      final int h = RealQuadraticClassNumber.count(n, false);
      return h > 1 && (h & 1) != 0 && RealQuadraticClassNumber.count(n, true) == h;
    });
  }
}
