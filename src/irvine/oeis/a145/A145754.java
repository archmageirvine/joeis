package irvine.oeis.a145;

import irvine.oeis.AlternatingGroupOrders;
import irvine.oeis.FiniteSequence;

/**
 * A145754 a(n) = number of elements of order n in simple group Alt(9) of order 181440.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A145754 extends FiniteSequence {

  /** Construct the sequence. */
  public A145754() {
    super(1, FINITE, AlternatingGroupOrders.count(9));
  }
}
