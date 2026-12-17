package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.a000.A000079;
import irvine.oeis.prime.PrimeSubsequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A174262 Primes of the form 21^(2^k) + 2.
 * @author Georg Fischer
 */
public class A174262 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A174262() {
    super(new SimpleTransformSequence(new A000079(), k -> Z.valueOf(21).pow(k.longValueExact()).add(2)));
  }
}
