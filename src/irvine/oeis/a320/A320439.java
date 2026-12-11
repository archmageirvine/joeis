package irvine.oeis.a320;

import irvine.math.partition.PrimeIndexPartition;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A320439 Number of factorizations of n into factors &gt; 1 where each factor's prime indices are relatively prime. Number of factorizations of n using elements of A289509.
 * @author Gregory Morse
 */
public class A320439 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A320439() {
    super(n -> new PrimeIndexPartition(n).gcd(0).isOne(), false);
  }
}
