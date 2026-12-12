package irvine.oeis.a138;

import irvine.math.group.PrimeRootSums;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A138326 Numbers not representable as p+g, where p is a prime and g is a primitive root of p.
 * @author Gregory Morse
 */
public class A138326 extends FilterSequence {

  /** Construct the sequence. */
  public A138326() {
    this(new PrimeRootSums(false));
  }

  private A138326(final PrimeRootSums sums) {
    super(1, new LambdaSequence(1, Z::valueOf), n -> sums.least(n.longValueExact()) == 0);
  }
}
