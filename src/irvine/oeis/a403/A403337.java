package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A403337 Expansion of T_10(q)/(q;q)_inf = 945*E_2(q)^5 - 6300*E_2(q)^3*E_4(q) + 10080*E_2(q)^2*E_6(q) - 5940*E_2(q)*E_4(q)^2 + 1216*E_4(q)*E_6(q), where T_10(q) = Sum_{k=-oo..oo} (-1)^k*(6*k+1)^10*q^(k*(3*k+1)/2).
 * @author Gregory Morse
 */
public class A403337 extends LambdaSequence {

  /** Construct the sequence. */
  public A403337() {
    super(0, n ->
      Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : Functions.SIGMA.z(9, Z.valueOf(n)).multiply(-264)
        .add(Z.valueOf(32400).multiply(n).multiply(Functions.SIGMA.z(7, Z.valueOf(n))))
        .subtract(Z.valueOf(n).pow(2).multiply(1088640).multiply(Functions.SIGMA.z(5, Z.valueOf(n))))
        .add(Z.valueOf(n).pow(3).multiply(10886400).multiply(Functions.SIGMA.z(3, Z.valueOf(n))))
        .subtract(Z.valueOf(n).pow(4).multiply(19595520).multiply(Functions.SIGMA.z(1, Z.valueOf(n)))));
  }
}
