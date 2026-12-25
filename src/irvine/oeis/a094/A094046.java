package irvine.oeis.a094;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A094046 Triangle read by rows: T(n,k) is the number of noncrossing connected graphs on n nodes on a circle, having exactly k four-sided faces, n&gt;=2, 0&lt;=k&lt;=floor(n/2)-1.
 * @author Gregory Morse
 */
public class A094046 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A094046() {
    super(2, 2, 1, 0, n -> Math.toIntExact(Math.floorDiv((long) n - 2, 2)), (n, k) -> new Q(Functions.BINOMIAL.z(Z.valueOf(n).add(k).subtract(2), Z.valueOf(k)).multiply(Integers.SINGLETON.sum(0, new Q(Z.valueOf(n).subtract(Z.TWO.multiply(k)).subtract(2), 3).floor().longValueExact(), i -> Functions.BINOMIAL.z(Z.valueOf(n).add(k).add(i).subtract(2), Z.valueOf(i)).multiply(Functions.BINOMIAL.z(Z.FOUR.multiply(n).subtract(4).subtract(k).subtract(i), Z.valueOf(n).subtract(Z.TWO.multiply(k)).subtract(2).subtract(Z.THREE.multiply(i)))))), Z.valueOf(n).subtract(1)).toZ());
  }
}
