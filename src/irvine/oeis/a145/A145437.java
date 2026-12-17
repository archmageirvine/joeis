package irvine.oeis.a145;

import irvine.oeis.AlternatingGroupOrders;
import irvine.oeis.FiniteSequence;

/**
 * A145437 a(n) = number of elements of order n in simple group Alt(12) of order 239500800.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A145437 extends FiniteSequence {

  /** Construct the sequence. */
  public A145437() {
    super(1, FINITE, AlternatingGroupOrders.count(12));
  }
}
