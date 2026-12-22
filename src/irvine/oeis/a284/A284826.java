package irvine.oeis.a284;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaTable;

/**
 * A284826 Irregular triangle T(n,k) for 1 &lt;= k &lt;= (n+1)/2: T(n,k) = number of primitive (aperiodic) palindromic structures of length n using exactly k different symbols.
 * @author Gregory Morse
 */
public class A284826 extends LambdaTable {

  /** Construct the sequence. */
  public A284826() {
    super(1, 1, n -> new Integer[] {1, (n + 1) / 2}, (n, k) ->
      Integers.SINGLETON.sumdiv(n,
            d -> Functions.STIRLING2.z((d + 1) / 2, k).multiply(Functions.MOBIUS.i(n / d))));
  }
}
