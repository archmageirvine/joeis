package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A143627 Decimal expansion of the constant E_3(2) := sum {k = 0.. inf} (-1)^floor(k/3)*k^2/k! = 1/1! + 2^2/2! - 3^2/3! - 4^2/4! - 5^2/5! + + + - - - ... = 0.68605 60507 ... .
 * @author Gregory Morse
 */
public class A143627 extends RapidRationalSum {

  /** Construct the sequence. */
  public A143627() {
    super(0, 1, 4, k -> new Q(Z.valueOf(k).square().multiply((k / 3 & 1) == 0 ? 1 : -1), Functions.FACTORIAL.z(k)));
  }
}
