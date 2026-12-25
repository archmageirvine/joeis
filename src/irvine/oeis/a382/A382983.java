package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A382983 a(n) is the number of solutions to n = x*y in positive integers x &lt;= y where x + y is prime.
 * @author Gregory Morse
 */
public class A382983 extends LambdaSequence {

  /** Construct the sequence. */
  public A382983() {
    super(1, A382983::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      Z.valueOf(d.compareTo(Z.valueOf(n)
      .divide(d)) <= 0 && d.add(Z.valueOf(n)
      .divide(d)).isProbablePrime()
      ? 1
      : 0));
  }
}
