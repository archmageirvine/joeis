package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A157018 Triangle T(n,k) read by rows: number of k-lists (ordered k-sets) of disjoint 2-subsets of an n-set, n&gt;1, 0&lt;k&lt;=floor(n/2).
 * @author Gregory Morse
 */
public class A157018 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A157018() {
    super(2, 2, 1, 1, n -> Math.floorDiv(n, 2), (n, k) -> Functions.FACTORIAL.z(n).divide(Functions.FACTORIAL.z(n - 2L * k)).shiftRight(k));
  }
}
