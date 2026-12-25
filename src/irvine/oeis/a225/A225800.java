package irvine.oeis.a225;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A225800 Triangle of rising diagonals of A011973 (with rows displayed as centered text).
 * @author Gregory Morse
 */
public class A225800 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A225800() {
    super(1, 1, 1, 0, n -> Math.toIntExact(Math.floorDiv(2L * n - 1, 3)), (n, k) -> Functions.BINOMIAL.z(Z.TWO.multiply(n).subtract(k).subtract(2).subtract(new Q(k, 2).floor().multiply(3)), new Q(k, 2).floor()));
  }
}
