package irvine.oeis.a138;

import irvine.math.group.PrimeRootSums;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A138306 Least prime p such that 2n = p + g, where g is a prime primitive root of p, or 0 if there is no such prime p.
 * @author Gregory Morse
 */
public class A138306 extends LambdaSequence {

  /** Construct the sequence. */
  public A138306() {
    this(new PrimeRootSums(true));
  }

  private A138306(final PrimeRootSums sums) {
    super(1, n -> Z.valueOf(sums.least(Math.multiplyExact(2, n))));
  }
}
