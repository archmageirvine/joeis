package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A129138 a(n) = number of positive divisors of n that are &lt;= phi(n), where phi(n) = A000010(n).
 * @author Gregory Morse
 */
public class A129138 extends LambdaSequence {

  /** Construct the sequence. */
  public A129138() {
    super(1, n -> DivisorAggregate.sum(Z.valueOf(n), d -> d.compareTo(Functions.PHI.z(n)) <= 0 ? Z.ONE : Z.ZERO));
  }
}
