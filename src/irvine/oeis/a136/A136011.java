package irvine.oeis.a136;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A136011 Irregular triangle read by rows, Stirling numbers of the second kind: columns shifted to allow (1, 1, 2, 2, 3, 3, ...) terms per row.
 * @author Gregory Morse
 */
public class A136011 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A136011() {
    super(1, 1, 1, 1, n -> Math.toIntExact(Math.floorDiv((long) n + 1, 2)), (n, k) -> Functions.STIRLING2.z(Z.valueOf(n).add(1).subtract(k), Z.valueOf(k)));
  }
}
