package irvine.oeis.a185;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A185786 Third accumulation array of A107985, by antidiagonals.
 * @author Gregory Morse
 */
public class A185786 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A185786() {
    super(1, 1, 1, 1, (n, k) -> new Q(Functions.BINOMIAL.z(Z.valueOf(k).add(3), Z.valueOf(4)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(3), Z.valueOf(4))).multiply(Z.valueOf(n).add(k).add(3)), 5).toZ());
  }
}
