package irvine.oeis.a219;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A219733 Decimal expansion of Sum_{n &gt;= 1} 1/p(n), where p(n) is the product of numbers n^2 + 1 to (n+1)^2 - 1.
 * @author Gregory Morse
 */
public class A219733 extends RapidRationalSum {

  /** Construct the sequence. */
  public A219733() {
    super(0, 1, 1,
      k -> new Q(Functions.FACTORIAL.z(k * k), Functions.FACTORIAL.z(k * (k + 2))));
  }
}
