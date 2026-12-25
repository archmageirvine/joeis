package irvine.oeis.a398;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A398912 Triangle read by rows: Number of functions f: [n] -&gt; [n] where the longest nondecreasing initial run has length k.
 * @author Gregory Morse
 */
public class A398912 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A398912() {
    super(0, 0, 0, (n, k) -> (Z.valueOf(n).equals(Z.valueOf(k)) ? new Q(Functions.BINOMIAL.z(Z.TWO.multiply(n).subtract(1), Z.valueOf(n))) : new Q(Functions.BINOMIAL.z(Z.valueOf(n).add(k).subtract(1), Z.valueOf(k).add(1)).multiply(k)).multiply(new Q(Z.valueOf(n)).pow(Z.valueOf(n).subtract(k).subtract(1).longValueExact()))).toZ());
  }
}
