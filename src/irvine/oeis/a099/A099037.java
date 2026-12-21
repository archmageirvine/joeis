package irvine.oeis.a099;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A099037 Triangle of diagonals of symmetric Krawtchouk matrices.
 * @author Gregory Morse
 */
public class A099037 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A099037() {
    super(0, 0, 0, (n, k) ->
      (Z.valueOf(k).compareTo(Z.valueOf(n)) <= 0) ? Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))
        .multiply(Integers.SINGLETON.sum(0, n, j -> Z.NEG_ONE.pow(j)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(j)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k), Z.valueOf(k).subtract(j))))) : Z.ZERO);
  }
}
