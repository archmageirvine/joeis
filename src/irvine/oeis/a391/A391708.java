package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A391708 Decimal expansion of the sum of the reciprocals of the positive Pell numbers.
 * @author Gregory Morse
 */
public class A391708 extends RapidRationalSum {

  /** Construct the sequence. */
  public A391708() {
    super(1, 1, 3, k -> new Q(1, Functions.PELL.z(k)));
  }
}
