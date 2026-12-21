package irvine.oeis.a368;

import java.util.Arrays;

import irvine.oeis.MultisetPartitionNumbers;

/**
 * A368603 Products of odd primes of squarefree index. MM-numbers of set multipartitions.
 * @author Gregory Morse
 */
public class A368603 extends MultisetPartitionNumbers {

  /** Construct the sequence. */
  public A368603() {
    super(p -> Arrays.stream(p).allMatch(t -> t.length > 0 && distinct(t)));
  }
}
