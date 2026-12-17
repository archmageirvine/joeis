package irvine.oeis.a351;

import irvine.oeis.ConjugatePartitionParity;

/**
 * A351977 Number of integer partitions of n with as many even parts as odd parts and as many even conjugate parts as odd conjugate parts.
 * @author Gregory Morse
 */
public class A351977 extends ConjugatePartitionParity {

  /** Construct the sequence. */
  public A351977() {
    super(p -> 2 * odd(p) == p.length && 2 * alternating(p) == p[0]);
  }
}
