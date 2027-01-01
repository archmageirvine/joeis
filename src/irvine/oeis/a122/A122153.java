package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A122153 Decimal expansion of Parity Prime Constant: Sum_{k&gt;=1} (-1)^(k+1) * 1/(2^prime(k)).
 * @author Gregory Morse
 */
public class A122153 extends RapidRationalSum {

  /** Construct the sequence. */
  public A122153() {
    super(0, 1, 2,
      k -> new Q((k & 1) == 0 ? -1 : 1, Z.ONE.shiftLeft(Functions.PRIME.i(k))));
  }
}
