package irvine.oeis.a350;

import irvine.oeis.ConjugatePartitionParity;

/**
 * A350948 Number of integer partitions of n with as many even parts as even conjugate parts.
 * @author Gregory Morse
 */
public class A350948 extends ConjugatePartitionParity {

  /** Construct the sequence. */
  public A350948() {
    super(p -> p.length - odd(p) == evenColumns(p));
  }
}
