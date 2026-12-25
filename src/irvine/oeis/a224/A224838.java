package irvine.oeis.a224;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A224838 Triangle read by rows, obtained from triangle A011973 by reading that array from right to left along the irregular paths shown in the figure.
 * @author Gregory Morse
 */
public class A224838 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A224838() {
    super(1, 1, 1, 1, n -> Math.toIntExact(Math.floorDiv(2L * n + 2, 3)), (n, k) -> Functions.BINOMIAL.z(Z.valueOf(n).subtract(new Q(Z.FOUR.multiply(n).add(15).subtract(Z.SIX.multiply(k)).add(Z.NEG_ONE.pow(k)), 12).floor()), Z.valueOf(n).subtract(new Q(Z.FOUR.multiply(n).add(15).subtract(Z.SIX.multiply(k)).add(Z.NEG_ONE.pow(k)), 12).floor()).subtract(new Q(Z.TWO.multiply(n).subtract(1), 3).floor()).add(k).subtract(1)));
  }
}
