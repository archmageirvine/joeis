package irvine.oeis.a216;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A216992 Decimal expansion of Sum_{n = 1, ..., infinity } 1/n^(2^n).
 * @author Gregory Morse
 */
public class A216992 extends RapidRationalSum {

  /** Construct the sequence. */
  public A216992() {
    super(1, 1, 1, k -> new Q(1, Z.valueOf(k).pow(Z.ONE.shiftLeft(k))));
  }
}
