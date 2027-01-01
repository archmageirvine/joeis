package irvine.oeis.a262;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A262153 Decimal expansion of Sum_{p prime} 1/(2^p-1), a prime equivalent of the Erd\u0151s-Borwein constant.
 * @author Gregory Morse
 */
public class A262153 extends RapidRationalSum {

  /** Construct the sequence. */
  public A262153() {
    super(0, 1, 2,
      k -> new Q(1, Z.ONE.shiftLeft(Functions.PRIME.i(k)).subtract(1)));
  }
}
