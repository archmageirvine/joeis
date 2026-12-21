package irvine.oeis.a324;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A324330 Decimal expansion of Sum_{k&gt;=1} 1/(n! - 1/2).
 * @author Gregory Morse
 */
public class A324330 extends RapidRationalSum {

  /** Construct the sequence. */
  public A324330() {
    super(1, 1, 1, k -> new Q(2, Functions.FACTORIAL.z(k).multiply2().subtract(1)));
  }
}
