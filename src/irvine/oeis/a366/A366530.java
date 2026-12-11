package irvine.oeis.a366;

import irvine.oeis.PrimeIndexFilter;

/**
 * A366530 Heinz numbers of integer partitions of even numbers with at least one odd part.
 * @author Gregory Morse
 */
public class A366530 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A366530() {
    super(1, p -> p.weight().isEven() && !p.parityGcd(true).isZero());
  }
}
