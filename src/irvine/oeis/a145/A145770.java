package irvine.oeis.a145;

import irvine.oeis.AlternatingGroupOrders;
import irvine.oeis.FiniteSequence;

/**
 * A145770 a(n) = number of elements of order n in simple group Alt(10) of order 1814400.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A145770 extends FiniteSequence {

  /** Construct the sequence. */
  public A145770() {
    super(1, FINITE, AlternatingGroupOrders.count(10));
  }
}
