package irvine.oeis.a214;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A214002 Number of compositions of n into ceiling(n/2) parts with 1 &lt;= each part &lt;=4.
 * @author Gregory Morse
 */
public class A214002 extends LambdaSequence {

  /** Construct the sequence. */
  public A214002() {
    super(1, n -> Integers.SINGLETON.sum(0, n / 8, k -> Binomial.binomial((n + 1) / 2, k).multiply(Binomial.binomial(n - 4 * k - 1, (n - 1) / 2)).multiply(Z.NEG_ONE.pow(k))));
  }
}
