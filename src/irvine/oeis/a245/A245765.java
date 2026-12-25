package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A245765 a(n) = (n+1)! * int(Gamma(n+x)/Gamma(x), x = 0..1).
 * @author Gregory Morse
 */
public class A245765 extends LambdaSequence {

  /** Construct the sequence. */
  public A245765() {
    super(0, n -> new Q(Functions.FACTORIAL.z(Z.valueOf(n).add(1))).multiply(Rationals.SINGLETON.sum(0, n, k -> new Q(Z.NEG_ONE.pow(Z.valueOf(n).subtract(k)).multiply(Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(k))), Z.valueOf(k).add(1)))).toZ());
  }
}
