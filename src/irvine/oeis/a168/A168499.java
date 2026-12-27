package irvine.oeis.a168;

import irvine.oeis.a159.A159911;

/**
 * A168499 Primes n of the form 100p+q with primes p and q, 98&gt;p&gt;q&gt;10.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A168499 extends A159911 {

  /** Construct the sequence. */
  public A168499() {
    super(9800, (p, q) -> q > 10 && q < p);
  }
}
