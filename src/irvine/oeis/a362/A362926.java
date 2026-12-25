package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A362926 Triangle read by rows: A113547 without its main diagonal.
 * @author Gregory Morse
 */
public class A362926 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A362926() {
    super(1, 1, 1, (n, m) -> Rationals.SINGLETON.sum(1, m, k -> new Q(Functions.STIRLING2.z(Z.valueOf(m).subtract(1), Z.valueOf(k).subtract(1))).multiply(new Q(Z.valueOf(k)).pow(Z.valueOf(n).subtract(m).add(1).longValueExact()))).toZ());
  }
}
