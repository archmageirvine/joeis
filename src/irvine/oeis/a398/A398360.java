package irvine.oeis.a398;

import irvine.math.function.Functions;
import irvine.oeis.cons.EulerAlternatingSum;

/**
 * A398360 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * H(k) / (2*k+1)^2, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A398360 extends EulerAlternatingSum {

  /** Construct the sequence. */
  public A398360() {
    super(0, 1, k -> Functions.HARMONIC.q(k).divide(2 * k + 1).divide(2 * k + 1));
  }
}
