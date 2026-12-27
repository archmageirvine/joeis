package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A371323 Decimal expansion of Sum_{k&gt;=1} 1/(2^k * Lucas(k!)).
 * @author Gregory Morse
 */
public class A371323 extends RapidRationalSum {

  /** Construct the sequence. */
  public A371323() {
    super(0, 1, 3, k -> new Q(1, Functions.LUCAS.z(Functions.FACTORIAL.l(k)).shiftLeft(k)));
  }
}
