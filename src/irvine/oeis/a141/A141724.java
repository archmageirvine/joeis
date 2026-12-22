package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A141724 Triangle T(n, k) = Sum_{m=0..k} Sum_{j=0..m} Multinomial(n-k-m-j, j, m, k), read by rows.
 * @author Gregory Morse
 */
public class A141724 extends LambdaTable {

  /** Construct the sequence. */
  public A141724() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      Integers.SINGLETON.sum(0, k, m -> Integers.SINGLETON.sum(0, m,
        j -> Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).subtract(m).subtract(j).add(m), Z.valueOf(m))
        .multiply(1).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).subtract(m).subtract(j)
        .add(m).add(k), Z.valueOf(k))).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).subtract(m)
        .subtract(j).add(m).add(k).add(j), Z.valueOf(j))))));
  }
}
