package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A134066 Triangle read by rows: T(n,k) = A134060(n,k) + A124927(n,k) - A007318(n,k).
 * @author Gregory Morse
 */
public class A134066 extends LambdaTable {

  /** Construct the sequence. */
  public A134066() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(3)
        .subtract(Z.valueOf(k).equals(Z.ZERO) ? Z.ONE : Z.ZERO)
        .subtract(Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : Z.ZERO)
        .add(Z.valueOf(k).equals(Z.ZERO) ? Z.ONE : Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))
        .multiply(2)).subtract(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))));
  }
}
