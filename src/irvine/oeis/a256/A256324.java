package irvine.oeis.a256;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A256324 a(n) = denominator of (1/n^3)*(-1/(n+1) + 16/(n+2) + 3/(4*(2*n+1)) - 81/(4*(2*n+3))), term of a BBP-type series representation of zeta(3) by V. Adamchik and S. Wagon.
 * @author Gregory Morse
 */
public class A256324 extends LambdaSequence {

  /** Construct the sequence. */
  public A256324() {
    super(1, n ->
      new Q(1, Z.valueOf(n).pow(3)).multiply(new Q(-1, Z.valueOf(n).add(1)).add(new Q(16, Z.valueOf(n)
        .add(2))).add(new Q(3, Z.TWO.multiply(n).add(1).multiply(4))).subtract(new Q(81, Z.TWO
        .multiply(n).add(3).multiply(4)))).den());
  }
}
