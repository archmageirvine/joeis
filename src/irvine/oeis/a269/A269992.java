package irvine.oeis.a269;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A269992 Decimal expansion of Sum_{n&gt;=1} 2^(1-n)/L(n), where L = A000032 (Lucas numbers).
 * @author Gregory Morse
 */
public class A269992 extends RapidRationalSum {

  /** Construct the sequence. */
  public A269992() {
    super(1, 1, 3, k -> new Q(1, Functions.LUCAS.z(k).shiftLeft(k - 1)));
  }
}
