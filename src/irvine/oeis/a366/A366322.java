package irvine.oeis.a366;

import irvine.oeis.PrimeIndexFilter;

/**
 * A366322 Heinz numbers of integer partitions containing at least one odd part. Numbers divisible by at least one prime of odd index.
 * @author Gregory Morse
 */
public class A366322 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A366322() {
    super(1, p -> !p.parityGcd(true).isZero());
  }
}
