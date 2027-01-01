package irvine.oeis.a393;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A393777 Decimal expansion of Sum_{k&gt;=1} ((prime(k+1)-1)/A002110(k+1))^2.
 * @author Gregory Morse
 */
public class A393777 extends RapidRationalSum {

  /** Construct the sequence. */
  public A393777() {
    super(0, 1, 2,
      k -> new Q(Functions.PRIME.z(k + 1).subtract(1), Functions.PRIMORIAL_COUNT.z(k + 1)).square());
  }
}
