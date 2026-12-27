package irvine.oeis.a246;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A246256 Triangular array read by rows. Row n lists the coefficients of the closed form of hypergeometric([1/2, -n/2, (1-n)/2], [], 4*z).
 * @author Gregory Morse
 */
public class A246256 extends LambdaTable {

  /** Construct the sequence. */
  public A246256() {
    super(0, 0, r -> new Integer[] {0, Math.floorDiv(r, 2)}, (n, k) ->
      Integers.SINGLETON.product(0, new Q(n, 2).floor().subtract(k).longValueExact(), j -> Z.TWO
        .multiply(j).subtract(1).square()).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.TWO.multiply(k)
        .add(Z.valueOf(n).mod(Z.TWO)))));
  }
}
