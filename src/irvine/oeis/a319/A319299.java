package irvine.oeis.a319;

import irvine.oeis.triangle.DivisorChainRows;

/**
 * A319299 Irregular triangle where T(n,k) is the number of integer partitions of n with GCD equal to the k-th divisor of n.
 * @author Gregory Morse
 */
public class A319299 extends DivisorChainRows {

  /** Construct the sequence. */
  public A319299() {
    super(1, n -> primitivePartitions(n, false));
  }
}
