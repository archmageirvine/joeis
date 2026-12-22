package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A156290 Triangle read by rows: alternating binomial coefficients with signs.
 * @author Gregory Morse
 */
public class A156290 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A156290() {
    super(1, 1, 1, (n, k) ->
      Z.NEG_ONE.pow(Z.valueOf(n).add(k)).multiply(Functions.BINOMIAL.z(Z.TWO.multiply(n), Z.valueOf(n)
        .add(k))));
  }
}
