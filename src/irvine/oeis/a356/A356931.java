package irvine.oeis.a356;

import irvine.math.partition.PrimeIndexPartition;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A356931 Number of multiset partitions of the prime indices of n into multisets of odd numbers. Number of factorizations of n into members of A066208.
 * @author Gregory Morse
 */
public class A356931 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A356931() {
    super(n -> new PrimeIndexPartition(n).parityGcd(false).isZero(), false);
  }
}
