package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A087920 Indices for which there is no twin prime pair between two consecutive prime-indexed primes.
 * @author Sean A. Irvine
 */
public class A087920 extends ComplementSequence {

  /** Construct the sequence. */
  public A087920() {
    super(1, Z.ONE, new A087919());
  }
}
