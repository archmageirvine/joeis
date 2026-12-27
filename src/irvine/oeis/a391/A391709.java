package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A391709 Decimal expansion of the alternating sum of the reciprocals of the positive Pell numbers.
 * @author Gregory Morse
 */
public class A391709 extends RapidRationalSum {

  /** Construct the sequence. */
  public A391709() {
    super(0, 1, 3, k -> new Q((k & 1) == 0 ? -1 : 1, Functions.PELL.z(k)));
  }
}
