package irvine.oeis.a398;

import irvine.math.function.Functions;
import irvine.oeis.cons.EulerAlternatingSum;

/**
 * A398357 Decimal expansion of Sum_{k&gt;=0} (-1)^k * H(2*k+1) / (2*k+1)^2, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A398357 extends EulerAlternatingSum {

  /** Construct the sequence. */
  public A398357() {
    super(0, 0, k -> Functions.HARMONIC.q(2 * k + 1).divide(2 * k + 1).divide(2 * k + 1));
  }
}
