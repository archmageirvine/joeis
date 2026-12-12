package irvine.oeis.a353;

import irvine.oeis.a080.A080398;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A353785 a(n) = A353783(n) / A080398(n).
 * @author Gregory Morse
 */
public class A353785 extends PairTransformSequence {

  /** Construct the sequence. */
  public A353785() {
    super(1, new A353783(), new A080398(), (n, u, v) -> u.divide(v));
  }
}
