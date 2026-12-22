package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A403381 Expansion of U_6(q) = (35*E_2(q)^3 - 42*E_2(q)*E_4(q) + 16*E_6(q))/9, where U_6(q) = (Sum_{j&gt;=1} (-1)^(j-1)*(2*j-1)^7*q^(j*(j-1)/2))/(q;q)_inf^3.
 * @author Gregory Morse
 */
public class A403381 extends LambdaSequence {

  /** Construct the sequence. */
  public A403381() {
    super(0, n ->
      Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : Functions.SIGMA.z(5, Z.valueOf(n)).multiply(-504)
        .add(Z.valueOf(5040).multiply(n).multiply(Functions.SIGMA.z(3, Z.valueOf(n))))
        .subtract(Z.valueOf(n).pow(2).multiply(6720).multiply(Functions.SIGMA.z(1, Z.valueOf(n)))));
  }
}
