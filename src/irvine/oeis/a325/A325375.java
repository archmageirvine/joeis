package irvine.oeis.a325;

import irvine.oeis.Combiner;

/**
 * A325375 a(n) = gcd(A325319(n), A325320(n)).
 * @author Gregory Morse
 */
public class A325375 extends Combiner {

  /** Construct the sequence. */
  public A325375() {
    super(1, new A325319(), new A325320(), GCD);
  }
}
