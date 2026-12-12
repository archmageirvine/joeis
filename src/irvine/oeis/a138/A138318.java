package irvine.oeis.a138;

import irvine.math.group.PrimeRootSums;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A138318 Even nonsquares not representable as p+g, where p is a prime and g is a prime primitive root of p.
 * @author Gregory Morse
 */
public class A138318 extends FilterSequence {

  /** Construct the sequence. */
  public A138318() {
    this(new PrimeRootSums(true));
  }

  private A138318(final PrimeRootSums sums) {
    super(1, new LambdaSequence(1, n -> Z.valueOf(Math.multiplyExact(2, n))), n -> !n.isSquare() && sums.least(n.longValueExact()) == 0);
  }
}
