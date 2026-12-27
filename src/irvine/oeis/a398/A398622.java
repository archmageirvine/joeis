package irvine.oeis.a398;

import irvine.math.function.Functions;
import irvine.oeis.cons.EulerAlternatingSum;

/**
 * A398622 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * H(2*k) * H(k,2) / k, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number, and H(k,2) = A007406(k)/A007407(k) is the k-th harmonic number of order 2.
 * @author Gregory Morse
 */
public class A398622 extends EulerAlternatingSum {

  /** Construct the sequence. */
  public A398622() {
    super(0, 1, 2, (k, h) -> Functions.HARMONIC.q(2 * k).multiply(h.apply(k)).divide(k));
  }
}
