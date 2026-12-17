package irvine.oeis.a352;

import irvine.oeis.ConjugatePartitionParity;

/**
 * A352129 Number of strict integer partitions of n with as many even conjugate parts as odd conjugate parts.
 * @author Gregory Morse
 */
public class A352129 extends ConjugatePartitionParity {

  /** Construct the sequence. */
  public A352129() {
    super(p -> strict(p) && 2 * alternating(p) == p[0]);
  }
}
