package irvine.oeis.a401;

import irvine.oeis.QuotientSequence;
import irvine.oeis.a369.A369008;

/**
 * A401912 a(n) = A401911(n) / A369008(n).
 * @author Gregory Morse
 */
public class A401912 extends QuotientSequence {

  /** Construct the sequence. */
  public A401912() {
    super(1, new A401911(), new A369008());
  }
}
