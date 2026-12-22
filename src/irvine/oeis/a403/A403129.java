package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A403129 Expansion of T_4(q)/(q;q)_inf = 3*E_2(q)^2 - 2*E_4(q), where T_4(q) = Sum_{k=-oo..oo} (-1)^k*(6*k+1)^4*q^(k*(3*k+1)/2).
 * @author Gregory Morse
 */
public class A403129 extends LambdaSequence {

  /** Construct the sequence. */
  public A403129() {
    super(0, n ->
      Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : Functions.SIGMA.z(3, Z.valueOf(n)).multiply(240)
        .subtract(Z.valueOf(864).multiply(n).multiply(Functions.SIGMA.z(1, Z.valueOf(n)))));
  }
}
