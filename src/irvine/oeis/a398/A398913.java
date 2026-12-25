package irvine.oeis.a398;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A398913 Table read by rows: the number of functions f: [n] -&gt; [n] where the longest initial run of strictly increasing values has length k.
 * @author Gregory Morse
 */
public class A398913 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A398913() {
    super(0, 0, 0, (n, k) -> (Z.valueOf(n).equals(Z.valueOf(k)) ? new Q(Z.ONE) : new Q(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(k).add(1)).multiply(k)).multiply(new Q(Z.valueOf(n)).pow(Z.valueOf(n).subtract(k).subtract(1).longValueExact()))).toZ());
  }
}
