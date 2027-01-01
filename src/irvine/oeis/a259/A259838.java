package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A259838 Decimal expansion of Sum_{n&gt;=0} 2^n/100^A055642(2^n).
 * @author Gregory Morse
 */
public class A259838 extends RapidRationalSum {

  /** Construct the sequence. */
  public A259838() {
    super(0, 0, -1,
      k -> new Q(Z.ONE.shiftLeft(k), Z.TEN.pow(2 * Functions.DIGIT_LENGTH.i(Z.ONE.shiftLeft(k)))));
  }
}
