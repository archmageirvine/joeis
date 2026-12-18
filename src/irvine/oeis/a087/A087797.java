package irvine.oeis.a087;

import irvine.oeis.UnionSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a168.A168363;

/**
 * A087797 Primes, squares of primes and cubes of primes.
 * @author Sean A. Irvine
 */
public class A087797 extends UnionSequence {

  /** Construct the sequence. */
  public A087797() {
    super(1, new A000040(), new A168363());
  }
}
