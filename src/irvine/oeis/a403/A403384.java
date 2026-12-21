package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A403384 Expansion of U_10(q) = (385*E_2(q)^5 - 1540*E_2(q)^3*E_4(q) - 660*E_2(q)*E_4(q)^2 + 1760*E_2(q)^2*E_6(q) + 64*E_4(q)*E_6(q))/9, where U_10(q) = (Sum_{j&gt;=1} (-1)^(j-1)*(2*j-1)^11*q^(j*(j-1)/2))/(q;q)_inf^3.
 * @author Gregory Morse
 */
public class A403384 extends LambdaSequence {

  /** Construct the sequence. */
  public A403384() {
    super(0, n ->
      Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : Functions.SIGMA.z(9, Z.valueOf(n)).multiply(-264)
        .add(Z.valueOf(13200).multiply(n).multiply(Functions.SIGMA.z(7, Z.valueOf(n))))
        .subtract(Z.valueOf(n).pow(2).multiply(190080).multiply(Functions.SIGMA.z(5, Z.valueOf(n))))
        .add(Z.valueOf(n).pow(3).multiply(887040).multiply(Functions.SIGMA.z(3, Z.valueOf(n))))
        .subtract(Z.valueOf(n).pow(4).multiply(887040).multiply(Functions.SIGMA.z(1, Z.valueOf(n)))));
  }
}
