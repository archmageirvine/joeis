package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A391707 Decimal expansion of the sum of the reciprocals of the odd-indexed Pell numbers.
 * @author Gregory Morse
 */
public class A391707 extends RapidRationalSum {

  /** Construct the sequence. */
  public A391707() {
    super(1, 1, 3, k -> new Q(1, Functions.PELL.z(2L * k - 1)));
  }
}
