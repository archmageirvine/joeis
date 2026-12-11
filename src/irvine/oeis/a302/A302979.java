package irvine.oeis.a302;

import irvine.oeis.PrimeIndexFilter;

/**
 * A302979 Powers of squarefree numbers whose prime indices are relatively prime. Heinz numbers of uniform partitions with relatively prime parts.
 * @author Gregory Morse
 */
public class A302979 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A302979() {
    super(1, p -> p.uniform() && p.gcd(0).isOne());
  }
}
