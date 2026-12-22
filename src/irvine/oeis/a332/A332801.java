package irvine.oeis.a332;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A332801 a(n) is the number of even results of n mod k, for 1 &lt; k &lt; n.
 * @author Gregory Morse
 */
public class A332801 extends LambdaSequence {

  /** Construct the sequence. */
  public A332801() {
    super(1, n ->
      Integers.SINGLETON.sum(2, Z.valueOf(n).subtract(1).longValueExact(), k -> Z.valueOf(n)
        .mod(Z.valueOf(k)).mod(Z.TWO).equals(Z.ZERO) ? Z.ONE : Z.ZERO));
  }
}
