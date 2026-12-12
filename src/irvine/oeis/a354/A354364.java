package irvine.oeis.a354;

import irvine.oeis.a003.A003973;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A354364 a(n) = A003973(n) / A354363(n).
 * @author Gregory Morse
 */
public class A354364 extends PairTransformSequence {

  /** Construct the sequence. */
  public A354364() {
    super(1, new A003973(), new A354363(), (n, u, v) -> u.divide(v));
  }
}
