package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A256140 Square array read by antidiagonals upwards: T(n,k) = n^A000120(k), n&gt;=0, k&gt;=0.
 * @author Gregory Morse
 */
public class A256140 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A256140() {
    super(0, 0, 0, 1, (n, k) -> (Z.valueOf(k).equals(Z.valueOf(0)) ? new Q(Z.valueOf(1)) : new Q(Z.valueOf(n)).pow(Functions.DIGIT_SUM.z(2, Z.valueOf(k)).longValueExact())).toZ());
  }
}
