package irvine.oeis.a391;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a325.A325565;

/**
 * A391246 Number of natural number pairs (x, y) such that x &gt;= y, x*y = n and n = A048720(x, A065621(y)).
 * @author Gregory Morse
 */
public class A391246 extends LambdaSequence {

  static int count(final Z n) {
    int count = 0;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (d.square().compareTo(n) <= 0 && A325565.matches(n, d)) {
        ++count;
      }
    }
    return count;
  }

  /** Construct the sequence. */
  public A391246() {
    super(1, n -> Z.valueOf(count(Z.valueOf(n))));
  }
}
