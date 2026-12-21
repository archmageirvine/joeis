package irvine.oeis.a356;

import java.util.Arrays;

import irvine.oeis.MultisetPartitionNumbers;

/**
 * A356955 MM-numbers of multisets of multisets, each covering an initial interval. Products of primes indexed by elements of A055932.
 * @author Gregory Morse
 */
public class A356955 extends MultisetPartitionNumbers {

  /** Construct the sequence. */
  public A356955() {
    super(p -> Arrays.stream(p).allMatch(t -> interval(t, true, false)));
  }
}
