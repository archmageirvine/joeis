package irvine.oeis.a384;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A384845 Array read by antidiagonals: T(n,m) is the number of spanning trees in the n X m rook graph K_n X K_m.
 * @author Gregory Morse
 */
public class A384845 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A384845() {
    super(1, 1, 1, 1, (n, m) -> new Q(Z.valueOf(n)).pow(Z.valueOf(n).subtract(2).longValueExact()).multiply(new Q(Z.valueOf(m)).pow(Z.valueOf(m).subtract(2).longValueExact())).multiply(Z.valueOf(n).add(m).pow(Z.valueOf(n).subtract(1).multiply(Z.valueOf(m).subtract(1)))).toZ());
  }
}
