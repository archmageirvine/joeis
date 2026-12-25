package irvine.oeis.a340;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A340660 A000079 is the first row. For the second row, subtract A001045. For the third row, subtract A001045 from the second one, etc. The resulting array is read by ascending antidiagonals.
 * @author Gregory Morse
 */
public class A340660 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A340660() {
    super(0, 0, 0, 1, (n, k) -> new Q(Z.ONE.shiftLeft(k)).subtract(new Q(Z.ONE.shiftLeft(k).subtract(Z.NEG_ONE.pow(k)).multiply(n), 3)).toZ());
  }
}
