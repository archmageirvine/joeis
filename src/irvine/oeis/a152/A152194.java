package irvine.oeis.a152;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A152194 Triangle read by rows, A034839 * A000012.
 * @author Gregory Morse
 */
public class A152194 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A152194() {
    super(0, 0, 1, 0, n -> Math.floorDiv(n, 2), (n, k) -> Integers.SINGLETON.sum(k, n / 2, j -> Binomial.binomial(n, 2 * j)));
  }
}
