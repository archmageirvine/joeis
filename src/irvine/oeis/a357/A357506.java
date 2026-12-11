package irvine.oeis.a357;

import irvine.oeis.a005.A005258;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A357506 a(n) = A005258(n)^3 * A005258(n-1).
 * @author Gregory Morse
 */
public class A357506 extends PairTransformSequence {

  /** Construct the sequence. */
  public A357506() {
    super(1, new A005258(), new A005258().skip(), (n, u, v) -> v.pow(3).multiply(u));
  }
}
