package irvine.oeis.a352;

import irvine.oeis.ConjugatePartitionParity;

/**
 * A352131 Number of strict integer partitions of n with same number of even parts as odd conjugate parts.
 * @author Gregory Morse
 */
public class A352131 extends ConjugatePartitionParity {

  /** Construct the sequence. */
  public A352131() {
    super(p -> strict(p) && p.length - odd(p) == alternating(p));
  }
}
