package irvine.oeis.a284;

import irvine.oeis.Combiner;
import irvine.oeis.a227.A227349;
import irvine.oeis.a227.A227350;

/**
 * A284582 a(n) = gcd(A227349(n), A227350(n)).
 * @author Gregory Morse
 */
public class A284582 extends Combiner {

  /** Construct the sequence. */
  public A284582() {
    super(0, new A227349(), new A227350(), GCD);
  }
}
