package irvine.oeis.a300;

import irvine.oeis.PrimeIndexFilter;

/**
 * A300061 Heinz numbers of integer partitions of even numbers.
 * @author Gregory Morse
 */
public class A300061 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A300061() {
    super(1, p -> p.weight().isEven());
  }
}
