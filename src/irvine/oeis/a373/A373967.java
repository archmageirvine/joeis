package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A373967 Triangle read by rows: T(n,k) = (-1)^n * n! + (-1)^(k+1) * k! for n &gt;= 2 and 1 &lt;= k &lt;= n-1.
 * @author Gregory Morse
 */
public class A373967 extends LambdaTable {

  /** Construct the sequence. */
  public A373967() {
    super(2, 2, r -> new Integer[] {1, r - 1}, (n, k) ->
      Z.NEG_ONE.pow(n).multiply(Functions.FACTORIAL.z(n)).add(Z.NEG_ONE.pow(Z.valueOf(k).add(1))
        .multiply(Functions.FACTORIAL.z(k))));
  }
}
