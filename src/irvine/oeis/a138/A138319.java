package irvine.oeis.a138;

import irvine.math.group.PrimeRootSums;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A138319 Number of ways in which 2n can be represented as p+g, where p is a prime and g is a prime primitive root of p.
 * @author Gregory Morse
 */
public class A138319 extends LambdaSequence {

  /** Construct the sequence. */
  public A138319() {
    this(new PrimeRootSums(true));
  }

  private A138319(final PrimeRootSums sums) {
    super(1, n -> Z.valueOf(sums.count(Math.toIntExact(Math.multiplyExact(2, n)))));
  }
}
