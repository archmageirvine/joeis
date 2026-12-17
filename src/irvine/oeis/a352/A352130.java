package irvine.oeis.a352;

import irvine.oeis.ConjugatePartitionParity;

/**
 * A352130 Number of strict integer partitions of n with as many odd parts as even conjugate parts.
 * @author Gregory Morse
 */
public class A352130 extends ConjugatePartitionParity {

  /** Construct the sequence. */
  public A352130() {
    super(p -> strict(p) && odd(p) == evenColumns(p));
  }
}
