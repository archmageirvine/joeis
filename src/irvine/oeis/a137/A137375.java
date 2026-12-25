package irvine.oeis.a137;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A137375 Triangle read by rows, T(n,k) = (-1)^k*{{n,k}} where {{n,k}} are the second-order Stirling set numbers, n&gt;=0, 0&lt;=k&lt;=n/2.
 * @author Gregory Morse
 */
public class A137375 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A137375() {
    super(0, 0, 1, 0, n -> Math.floorDiv(n, 2), (n, k) -> Integers.SINGLETON.sum(0, k, j -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k).subtract(j)).multiply(Functions.STIRLING2.z(Z.valueOf(n).subtract(k).add(j), Z.valueOf(j))).multiply(Z.NEG_ONE.pow(j))));
  }
}
