package irvine.oeis.a348;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A348333 Decimal expansion of Sum_{n=-oo..oo} 1/(n^2)!.
 * @author Gregory Morse
 */
public class A348333 extends RapidRationalSum {

  /** Construct the sequence. */
  public A348333() {
    super(1, 0, 1, k -> new Q(k == 0 ? 1 : 2, Functions.FACTORIAL.z((long) k * k)));
  }
}
