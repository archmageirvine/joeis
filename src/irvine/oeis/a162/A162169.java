package irvine.oeis.a162;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A162169 Exponential series expansion of (cos(x) - sin(x))*cosh(t*x) + sinh(t*x).
 * @author Gregory Morse
 */
public class A162169 extends LambdaTable {

  /** Construct the sequence. */
  public A162169() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) ->
      ((Z.valueOf(n).subtract(k).mod(Z.FOUR).equals(Z.ONE) || Z.valueOf(n).subtract(k)
        .mod(Z.FOUR).equals(Z.TWO)) ? Z.valueOf(-1) : Z.ONE).multiply((Z.valueOf(n)
        .compareTo(Z.valueOf(k)) >= 0) ? Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k)
        .subtract(1)) : Z.ZERO).multiply(((Z.valueOf(n).compareTo(Z.valueOf(k)) > 0) && Z.valueOf(k)
        .mod(Z.TWO).equals(Z.ZERO)) ? Z.ZERO : Z.ONE));
  }
}
