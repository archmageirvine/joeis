package irvine.oeis.a366;

import irvine.oeis.PrimeIndexFilter;

/**
 * A366529 Heinz numbers of integer partitions of even numbers with at least one even part.
 * @author Gregory Morse
 */
public class A366529 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A366529() {
    super(1, p -> p.weight().isEven() && !p.parityGcd(false).isZero());
  }
}
