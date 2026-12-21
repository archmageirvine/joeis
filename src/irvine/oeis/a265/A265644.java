package irvine.oeis.a265;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A265644 Triangle read by rows: T(n,m) is the number of quaternary words of length n with m strictly increasing runs (0 &lt;= m &lt;= n).
 * @author Gregory Morse
 */
public class A265644 extends LambdaTable {

  /** Construct the sequence. */
  public A265644() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      Integers.SINGLETON.sum(0, k, j -> Z.NEG_ONE.pow(Z.valueOf(k).subtract(j))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(k).subtract(j)))
        .multiply(Functions.BINOMIAL.z(Z.FOUR.multiply(j), Z.valueOf(n)))));
  }
}
