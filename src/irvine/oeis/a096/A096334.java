package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A096334 Triangle read by rows: T(n,k) = prime(n)#/prime(k)#, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A096334 extends LambdaTable {

  /** Construct the sequence. */
  public A096334() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      Integers.SINGLETON.product(Z.valueOf(k).add(1).longValueExact(), n, j -> Functions.PRIME.z(j)));
  }
}
