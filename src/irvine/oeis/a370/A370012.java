package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A370012 Decimal expansion of Sum_{k&gt;=0} (-1)^k / (k^2 + k)!.
 * @author Gregory Morse
 */
public class A370012 extends RapidRationalSum {

  /** Construct the sequence. */
  public A370012() {
    super(0, 0, 0, k -> new Q((k & 1) == 0 ? 1 : -1, Functions.FACTORIAL.z(k * (k + 1L))));
  }
}
