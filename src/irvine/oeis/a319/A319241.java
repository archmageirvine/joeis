package irvine.oeis.a319;

import irvine.oeis.PrimeIndexFilter;

/**
 * A319241 Heinz numbers of strict integer partitions of even numbers. Squarefree numbers whose prime indices sum to an even number.
 * @author Gregory Morse
 */
public class A319241 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A319241() {
    super(1, p -> p.length() == p.distinct() && p.weight().isEven());
  }
}
