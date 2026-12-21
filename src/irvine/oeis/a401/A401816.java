package irvine.oeis.a401;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A401816 Expansion of T_8(q)/(q;q)_inf = 105*E_2(q)^4 - 420*E_2(q)^2*E_4(q) + 448*E_2(q)*E_6(q) - 132*E_4(q)^2, where T_8(q) = Sum_{k=-oo..oo} (-1)^k*(6*k+1)^8*q^(k*(3*k+1)/2).
 * @author Gregory Morse
 */
public class A401816 extends LambdaSequence {

  /** Construct the sequence. */
  public A401816() {
    super(0, n ->
      Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : Functions.SIGMA.z(7, Z.valueOf(n)).multiply(480)
        .subtract(Z.valueOf(28224).multiply(n).multiply(Functions.SIGMA.z(5, Z.valueOf(n))))
        .add(Z.valueOf(n).pow(2).multiply(362880).multiply(Functions.SIGMA.z(3, Z.valueOf(n))))
        .subtract(Z.valueOf(n).pow(3).multiply(725760).multiply(Functions.SIGMA.z(1, Z.valueOf(n)))));
  }
}
