package irvine.oeis.a218;

import irvine.oeis.Combiner;
import irvine.oeis.a173.A173601;
import irvine.oeis.a179.A179016;

/**
 * A218604 a(n) = A173601(n) - A179016(n).
 * @author Gregory Morse
 */
public class A218604 extends Combiner {

  /** Construct the sequence. */
  public A218604() {
    super(0, new A173601(), new A179016(), SUBTRACT);
  }
}
