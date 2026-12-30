package irvine.oeis.a218;

import irvine.oeis.Combiner;
import irvine.oeis.a179.A179016;
import irvine.oeis.a213.A213708;

/**
 * A218603 a(n) = A179016(n) - A213708(n).
 * @author Gregory Morse
 */
public class A218603 extends Combiner {

  /** Construct the sequence. */
  public A218603() {
    super(0, new A179016(), new A213708(), SUBTRACT);
  }
}
