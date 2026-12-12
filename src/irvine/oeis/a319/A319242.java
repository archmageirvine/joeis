package irvine.oeis.a319;

import irvine.oeis.PrimeIndexFilter;

/**
 * A319242 Heinz numbers of strict integer partitions of odd numbers. Squarefree numbers whose prime indices sum to an odd number.
 * @author Gregory Morse
 */
public class A319242 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A319242() {
    super(1, p -> p.length() == p.distinct() && p.weight().isOdd());
  }
}
