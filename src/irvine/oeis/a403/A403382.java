package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A403382 Expansion of U_8(q) = (35*E_2(q)^4 - 84*E_2(q)^2*E_4(q) - 12*E_4(q)^2 + 64*E_2(q)*E_6(q))/3, where U_8(q) = (Sum_{j&gt;=1} (-1)^(j-1)*(2*j-1)^9*q^(j*(j-1)/2))/(q;q)_inf^3.
 * @author Gregory Morse
 */
public class A403382 extends LambdaSequence {

  /** Construct the sequence. */
  public A403382() {
    super(0, n ->
      Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : Functions.SIGMA.z(7, Z.valueOf(n)).multiply(480)
        .subtract(Z.valueOf(12096).multiply(n).multiply(Functions.SIGMA.z(5, Z.valueOf(n))))
        .add(Z.valueOf(n).pow(2).multiply(72576).multiply(Functions.SIGMA.z(3, Z.valueOf(n))))
        .subtract(Z.valueOf(n).pow(3).multiply(80640).multiply(Functions.SIGMA.z(1, Z.valueOf(n)))));
  }
}
