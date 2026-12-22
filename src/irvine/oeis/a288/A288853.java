package irvine.oeis.a288;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A288853 Triangle read by rows: T(n,k) is the number of surjective linear mappings from an n-dimensional vector space over F_2 onto a k-dimensional vector space, n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A288853 extends LambdaTable {

  /** Construct the sequence. */
  public A288853() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      Integers.SINGLETON.product(0, Z.valueOf(k).subtract(1).longValueExact(), j -> Z.ONE.shiftLeft(n)
        .subtract(Z.ONE.shiftLeft(j))));
  }
}
