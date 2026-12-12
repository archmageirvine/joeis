package irvine.oeis.a300;

import irvine.oeis.PrimeIndexFilter;

/**
 * A300063 Heinz numbers of integer partitions of odd numbers.
 * @author Gregory Morse
 */
public class A300063 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A300063() {
    super(1, p -> p.weight().isOdd());
  }
}
