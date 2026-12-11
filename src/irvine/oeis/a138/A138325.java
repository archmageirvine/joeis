package irvine.oeis.a138;

import irvine.math.group.PrimeRootSums;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A138325 Least prime p such that n = p + g, where g is a primitive root of p, or 0 if there is no such prime p.
 * @author Gregory Morse
 */
public class A138325 extends LambdaSequence {

  /** Construct the sequence. */
  public A138325() {
    this(new PrimeRootSums(false));
  }

  private A138325(final PrimeRootSums sums) {
    super(1, n -> Z.valueOf(sums.least(n)));
  }
}
