package irvine.oeis.a184;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A184174 Triangle read by rows: T(n,k) is the number of partitions of the set {1,2,...,n} having k adjacent blocks of size 2, i.e., blocks of the form (i,i+1) (0 &lt;= k &lt;= floor(n/2)).
 * @author Gregory Morse
 */
public class A184174 extends LambdaTable {

  /** Construct the sequence. */
  public A184174() {
    super(0, 0, r -> new Integer[] {0, Math.floorDiv(r, 2)}, (n, k) ->
      Integers.SINGLETON.sum(k, new Q(n, 2).floor().longValueExact(), j -> Z.NEG_ONE.pow(Z.valueOf(k)
        .add(j)).multiply(Functions.BINOMIAL.z(Z.valueOf(j), Z.valueOf(k)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(j), Z.valueOf(j)))
        .multiply(Functions.BELL.z(Z.valueOf(n).subtract(Z.TWO.multiply(j))))));
  }
}
