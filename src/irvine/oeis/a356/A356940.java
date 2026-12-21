package irvine.oeis.a356;

import java.util.Arrays;

import irvine.oeis.MultisetPartitionNumbers;

/**
 * A356940 MM-numbers of multisets of initial intervals. Products of elements of A062447 (primes indexed by primorials A002110).
 * @author Gregory Morse
 */
public class A356940 extends MultisetPartitionNumbers {

  /** Construct the sequence. */
  public A356940() {
    super(p -> Arrays.stream(p).allMatch(t -> interval(t, true, true)));
  }
}
