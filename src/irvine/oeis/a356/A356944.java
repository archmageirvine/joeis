package irvine.oeis.a356;

import java.util.Arrays;

import irvine.oeis.MultisetPartitionNumbers;

/**
 * A356944 MM-numbers of multisets of gapless multisets of positive integers. Products of primes indexed by elements of A073491.
 * @author Gregory Morse
 */
public class A356944 extends MultisetPartitionNumbers {

  /** Construct the sequence. */
  public A356944() {
    super(p -> Arrays.stream(p).allMatch(t -> interval(t, false, false)));
  }
}
