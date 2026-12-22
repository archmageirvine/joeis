package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A403380 Expansion of U_4(q) = (5*E_2(q)^2 - 2*E_4(q))/3, where U_4(q) = (Sum_{j&gt;=1} (-1)^(j-1)*(2*j-1)^5*q^(j*(j-1)/2))/(q;q)_inf^3.
 * @author Gregory Morse
 */
public class A403380 extends LambdaSequence {

  /** Construct the sequence. */
  public A403380() {
    super(0, n ->
      Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : Functions.SIGMA.z(3, Z.valueOf(n)).multiply(240)
        .subtract(Z.valueOf(480).multiply(n).multiply(Functions.SIGMA.z(1, Z.valueOf(n)))));
  }
}
