package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A104003 (3/4)*(27*n^2-137*n+180)*n^(n-6)*(2*n-6)!/(n-3)!.
 * @author Gregory Morse
 */
public class A104003 extends LambdaSequence {

  /** Construct the sequence. */
  public A104003() {
    super(4, n -> new Q(3, 4).multiply(Z.valueOf(n).pow(2).multiply(27).subtract(Z.valueOf(137).multiply(n)).add(180)).multiply(new Q(Z.valueOf(n)).pow(Z.valueOf(n).subtract(6).longValueExact())).multiply(Functions.FACTORIAL.z(Z.valueOf(2).multiply(n).subtract(6))).divide(Functions.FACTORIAL.z(Z.valueOf(n).subtract(3))).toZ());
  }
}
