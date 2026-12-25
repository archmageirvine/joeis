package irvine.oeis.a190;

import irvine.factor.prime.Fast;
import irvine.oeis.recur.MarkedSetPartitionRows;

/**
 * A190529 The number of set partitions of {1,2,...,n} into a prime number of blocks each of which contains a prime number of elements.
 * @author Gregory Morse
 */
public class A190529 extends MarkedSetPartitionRows {

  /** Construct the sequence. */
  public A190529() {
    super(4, 4, n -> n / 2, k -> 1, k -> PRIME.isPrime(k), false, false, k -> PRIME.isPrime(k));
  }

  private static final Fast PRIME = new Fast();
}
