package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A371649 Decimal expansion of Sum_{k&gt;=0} 1/Lucas(5^k).
 * @author Gregory Morse
 */
public class A371649 extends RapidRationalSum {

  /** Construct the sequence. */
  public A371649() {
    super(1, 0, 0, k -> new Q(1, Functions.LUCAS.z(Z.FIVE.pow(k))));
  }
}
