package irvine.oeis.a338;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A338796 Triangle T read by rows: T(n, k) is the k-th row sum of the symmetric Toeplitz matrix M(n) whose first row consists of a single zero followed by successive positive integers repeated (A004526).
 * @author Gregory Morse
 */
public class A338796 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A338796() {
    super(1, 1, 1, (n, k) -> new Q(Z.NEG_ONE.pow(k).add(Z.NEG_ONE.pow(Z.valueOf(n).subtract(k).add(1))).add(Z.valueOf(k).square().multiply(4)).add(Z.FOUR.multiply(n)).add(Z.valueOf(n).square().multiply(2)).subtract(Z.FOUR.multiply(k).multiply(Z.valueOf(n).add(1))), 8).toZ());
  }
}
