package irvine.oeis.a389;

import irvine.oeis.Combiner;

/**
 * A389209 a(n) = gcd(A389207(n), A389208(n)).
 * @author Gregory Morse
 */
public class A389209 extends Combiner {

  /** Construct the sequence. */
  public A389209() {
    super(1, new A389207(), new A389208(), GCD);
  }
}
