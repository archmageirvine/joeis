package irvine.oeis.a401;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A401152 Triangle read by rows: T(n,k) is the signature of the permutation (k mod n, 2*k mod n, ..., (n-1)*k mod n), n &gt;= 1, 1 &lt;= k &lt;= n; T(n,k) = 0 if k is not coprime to n.
 * @author Gregory Morse
 */
public class A401152 extends LambdaTable {

  /** Construct the sequence. */
  public A401152() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) ->
      Z.valueOf(n).mod(Z.TWO).equals(Z.ONE) ? Functions.KRONECKER.z(Z.valueOf(k),
        Z.valueOf(n)) : (Functions.GCD.z(Z.valueOf(k), Z.valueOf(n)).equals(Z.ONE) ? ((Z.valueOf(n)
        .mod(Z.FOUR).equals(Z.ZERO) && Z.valueOf(k)
        .mod(Z.FOUR).equals(Z.THREE)) ? Z.valueOf(-1) : Z.ONE) : Z.ZERO));
  }
}
