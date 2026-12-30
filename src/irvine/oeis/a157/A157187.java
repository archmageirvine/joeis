package irvine.oeis.a157;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A157187 Number of ways to write n as p*q-(p+q) with primes p &lt;= q.
 * @author Gregory Morse
 */
public class A157187 extends LambdaSequence {

  static Z representations(final Z t) {
    // (p - 1)(q - 1) = t.
    long count = 0;
    for (final Z d : Jaguar.factor(t).divisorsSorted()) {
      if (d.square().compareTo(t) > 0) {
        break;
      }
      if (d.add(1).isProbablePrime() && t.divide(d).add(1).isProbablePrime()) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }

  /** Construct the sequence. */
  public A157187() {
    super(0, n -> representations(Z.valueOf(n).add(1)));
  }
}
