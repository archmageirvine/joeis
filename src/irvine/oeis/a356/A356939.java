package irvine.oeis.a356;

import java.util.Arrays;

import irvine.oeis.MultisetPartitionNumbers;

/**
 * A356939 MM-numbers of multisets of intervals. Products of primes indexed by members of A073485.
 * @author Gregory Morse
 */
public class A356939 extends MultisetPartitionNumbers {

  /** Construct the sequence. */
  public A356939() {
    super(p -> Arrays.stream(p).allMatch(t -> interval(t, false, true)));
  }
}
