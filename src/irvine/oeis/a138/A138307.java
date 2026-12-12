package irvine.oeis.a138;

import irvine.math.group.PrimeRootSums;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A138307 Even numbers not representable as p+g, where p is a prime and g is a prime primitive root of p.
 * @author Gregory Morse
 */
public class A138307 extends FilterSequence {

  /** Construct the sequence. */
  public A138307() {
    this(new PrimeRootSums(true));
  }

  private A138307(final PrimeRootSums sums) {
    super(1, new LambdaSequence(1, n -> Z.valueOf(Math.multiplyExact(2, n))), n -> sums.least(n.longValueExact()) == 0);
  }
}
