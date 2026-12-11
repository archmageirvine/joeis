package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.PrimeIndexFilter;

/**
 * A318978 Heinz numbers of integer partitions with a common divisor &gt; 1.
 * @author Gregory Morse
 */
public class A318978 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A318978() {
    super(1, p -> p.gcd(0).compareTo(Z.ONE) > 0);
  }
}
