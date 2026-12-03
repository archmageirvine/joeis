package irvine.oeis.a304;

import irvine.oeis.transform.AffineSubsequence;
import irvine.oeis.a069.A069097;

/**
 * A304275 a(n) = Sum_{k = 1..n} gcd(k,n) / cos(Pi*k/n)^2 for odd n.
 * @author Gregory Morse
 */
public class A304275 extends AffineSubsequence {

  /** Construct the sequence. */
  public A304275() {
    super(1, new A069097(), 2, -1);
  }
}
