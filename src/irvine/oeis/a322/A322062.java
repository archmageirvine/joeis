package irvine.oeis.a322;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A322062 Sums of pairs of consecutive terms of Pascal's triangle read by row.
 * @author Gregory Morse
 */
public class A322062 extends LambdaTable {

  /** Construct the sequence. */
  public A322062() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      (Z.valueOf(k).compareTo(Z.valueOf(n)) < 0) ? Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))
        .add(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k).add(1))) : Functions.BINOMIAL.z(Z.valueOf(n),
        Z.valueOf(k)).add(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.ZERO)));
  }
}
