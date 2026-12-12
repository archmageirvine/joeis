package irvine.oeis.a318;

import irvine.oeis.PrimeIndexFilter;

/**
 * A318981 Numbers whose prime indices plus 1 are relatively prime.
 * @author Gregory Morse
 */
public class A318981 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A318981() {
    super(1, p -> p.length() == 0 || p.gcd(1).isOne());
  }
}
