package irvine.oeis.a351;

import irvine.oeis.ConjugatePartitionParity;

/**
 * A351976 Number of integer partitions of n with (1) as many odd parts as odd conjugate parts and (2) as many even parts as even conjugate parts.
 * @author Gregory Morse
 */
public class A351976 extends ConjugatePartitionParity {

  /** Construct the sequence. */
  public A351976() {
    super(p -> p.length == p[0] && odd(p) == alternating(p));
  }
}
