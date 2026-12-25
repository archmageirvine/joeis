package irvine.oeis.a321;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A321434 Triangle read by rows; T(n,k) is the number of achiral rows of n colors using exactly k colors.
 * @author Gregory Morse
 */
public class A321434 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A321434() {
    super(0, 0, 1, 0, n -> Math.toIntExact(Math.floorDiv((long) n + 1, 2)), (n, k) -> Functions.FACTORIAL.z(k).multiply(Functions.STIRLING2.z(new Q(n, 2).ceiling(), Z.valueOf(k))));
  }
}
