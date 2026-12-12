package irvine.oeis.a138;

import irvine.math.group.PrimeRootSums;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A138328 Number of ways in which n can be represented as p+g, where p is a prime and g is a primitive root of p.
 * @author Gregory Morse
 */
public class A138328 extends LambdaSequence {

  /** Construct the sequence. */
  public A138328() {
    this(new PrimeRootSums(false));
  }

  private A138328(final PrimeRootSums sums) {
    super(1, n -> Z.valueOf(sums.count(Math.toIntExact(n))));
  }
}
