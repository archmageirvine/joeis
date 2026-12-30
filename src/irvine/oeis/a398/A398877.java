package irvine.oeis.a398;

import irvine.math.group.RealQuadraticClassNumber;
import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003658;

/**
 * A398877 Fundamental discriminants D &gt; 0 of real quadratic fields such that the class number h(D) is odd and that the narrow class number has h+(D) = 2*h(D).
 * @author Gregory Morse
 */
public class A398877 extends FilterSequence {

  /** Construct the sequence. */
  public A398877() {
    super(1, new A003658().skip(), d -> {
      final int n = d.intValueExact();
      final int h = RealQuadraticClassNumber.count(n, false);
      return (h & 1) != 0 && RealQuadraticClassNumber.count(n, true) != h;
    });
  }
}
