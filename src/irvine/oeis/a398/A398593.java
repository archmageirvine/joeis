package irvine.oeis.a398;

import irvine.math.function.Functions;
import irvine.oeis.cons.EulerAlternatingSum;

/**
 * A398593 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * H(2*k)^2/k^2, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A398593 extends EulerAlternatingSum {

  /** Construct the sequence. */
  public A398593() {
    super(1, 1, k -> Functions.HARMONIC.q(2 * k).divide(k).square());
  }
}
