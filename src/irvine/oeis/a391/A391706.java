package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A391706 Decimal expansion of the sum of the reciprocals of the positive even-indexed Pell numbers.
 * @author Gregory Morse
 */
public class A391706 extends RapidRationalSum {

  /** Construct the sequence. */
  public A391706() {
    super(0, 1, 3, k -> new Q(1, Functions.PELL.z(2L * k)));
  }
}
