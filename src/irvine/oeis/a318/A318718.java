package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.PrimeIndexFilter;

/**
 * A318718 Heinz numbers of strict integer partitions with a common divisor &gt; 1.
 * @author Gregory Morse
 */
public class A318718 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A318718() {
    super(1, p -> p.length() == p.distinct() && p.gcd(0).compareTo(Z.ONE) > 0);
  }
}
