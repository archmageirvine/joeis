package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A370013 Decimal expansion of Sum_{k&gt;=0} 1/(k^2 + k)!.
 * @author Gregory Morse
 */
public class A370013 extends RapidRationalSum {

  /** Construct the sequence. */
  public A370013() {
    super(1, 0, 0, k -> new Q(1, Functions.FACTORIAL.z(k * (k + 1L))));
  }
}
