package irvine.oeis.a185;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A185263 Triangle T(n,k) read by rows: coefficients (in compressed forms) in order of decreasing exponents of polynomials p_n(t) related to Hultman numbers.
 * @author Gregory Morse
 */
public class A185263 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A185263() {
    super(0, 0, 1, 0, n -> Math.floorDiv(n, 2), (n, k) -> new Q(Functions.STIRLING1.z(Z.valueOf(n).add(2), Z.valueOf(n).subtract(Z.TWO.multiply(k)).add(1)).abs(), Functions.BINOMIAL.z(Z.valueOf(n).add(2), Z.TWO)).toZ());
  }
}
