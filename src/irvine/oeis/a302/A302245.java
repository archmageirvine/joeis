package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A302245 Maximum remainder of p*q divided by p+q with 0 &lt; p &lt;= q &lt;= n.
 * @author Gregory Morse
 */
public class A302245 extends LambdaSequence {

  /** Construct the sequence. */
  public A302245() {
    super(1, n -> n < 7 ? Z.valueOf((n + 2) * (n + 4) / 9)
      : Z.valueOf(n - 2).multiply2().subtract(Z.NEG_ONE.pow(n)));
  }
}
