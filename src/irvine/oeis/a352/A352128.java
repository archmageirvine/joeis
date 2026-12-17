package irvine.oeis.a352;

import irvine.oeis.ConjugatePartitionParity;

/**
 * A352128 Number of strict integer partitions of n with (1) as many even parts as odd parts, and (2) as many even conjugate parts as odd conjugate parts.
 * @author Gregory Morse
 */
public class A352128 extends ConjugatePartitionParity {

  /** Construct the sequence. */
  public A352128() {
    super(p -> strict(p) && 2 * odd(p) == p.length && 2 * alternating(p) == p[0]);
  }
}
