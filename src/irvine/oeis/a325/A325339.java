package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A325339 Number of divisors of n^3 that are &lt;= n.
 * @author Gregory Morse
 */
public class A325339 extends LambdaSequence {

  /** Construct the sequence. */
  public A325339() {
    super(1, n -> DivisorAggregate.sum(Z.valueOf(n).pow(3), d -> Z.valueOf(d.compareTo(Z.valueOf(n)) <= 0 ? 1 : 0)));
  }
}
