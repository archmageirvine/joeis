package irvine.oeis.a145;

import irvine.oeis.AlternatingGroupOrders;
import irvine.oeis.FiniteSequence;

/**
 * A145753 a(n) = number of elements of order n in simple group Alt(8) of order 20160.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A145753 extends FiniteSequence {

  /** Construct the sequence. */
  public A145753() {
    super(1, FINITE, AlternatingGroupOrders.count(8));
  }
}
