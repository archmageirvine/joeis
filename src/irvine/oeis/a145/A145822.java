package irvine.oeis.a145;

import irvine.oeis.AlternatingGroupOrders;
import irvine.oeis.FiniteSequence;

/**
 * A145822 a(n) = number of elements of order n in simple group Alt(11) of order 19958400.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A145822 extends FiniteSequence {

  /** Construct the sequence. */
  public A145822() {
    super(1, FINITE, AlternatingGroupOrders.count(11));
  }
}
