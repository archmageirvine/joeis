package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A403197 Expansion of T_6(q)/(q;q)_inf = 15*E_2(q)^3 - 30*E_2(q)*E_4(q) + 16*E_6(q), where T_6(q) = Sum_{k=-oo..oo} (-1)^k*(6*k+1)^6*q^(k*(3*k+1)/2).
 * @author Gregory Morse
 */
public class A403197 extends LambdaSequence {

  /** Construct the sequence. */
  public A403197() {
    super(0, n ->
      Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : Functions.SIGMA.z(5, Z.valueOf(n)).multiply(-504)
        .add(Z.valueOf(10800).multiply(n).multiply(Functions.SIGMA.z(3, Z.valueOf(n))))
        .subtract(Z.valueOf(n).pow(2).multiply(25920).multiply(Functions.SIGMA.z(1, Z.valueOf(n)))));
  }
}
