package irvine.oeis.a263;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A263985 Triangle of signed Eulerian numbers on involutions, read by rows.
 * @author Gregory Morse
 */
public class A263985 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A263985() {
    super(1, 1, 0, (n, k) -> Integers.SINGLETON.sum(0, Z.valueOf(k).add(1).longValueExact(), m -> Z.NEG_ONE.pow(Z.valueOf(k).subtract(m).add(1)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(k).subtract(m).add(1))).multiply(Integers.SINGLETON.sum(0, new Q(n, 2).floor().longValueExact(), j -> Z.NEG_ONE.pow(j).multiply(Functions.BINOMIAL.z(Functions.BINOMIAL.z(Z.valueOf(m).add(1), Z.TWO).add(j).subtract(1), Z.valueOf(j))).multiply(Functions.BINOMIAL.z(Z.valueOf(m), Z.valueOf(n).subtract(Z.TWO.multiply(j))))))));
  }
}
