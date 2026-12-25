package irvine.oeis.a132;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A132460 Irregular triangle read by rows of the initial floor(n/2) + 1 coefficients of 1/C(x)^n, where C(x) is the g.f. of the Catalan sequence (A000108).
 * @author Gregory Morse
 */
public class A132460 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A132460() {
    super(0, 0, 1, 0, n -> Math.floorDiv(n, 2), (n, k) -> n == 0 && k == 0 ? Z.ONE : Z.NEG_ONE.pow(k).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k), Z.valueOf(k)).add(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).subtract(1), Z.valueOf(k).subtract(1)))));
  }
}
