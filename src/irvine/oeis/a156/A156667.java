package irvine.oeis.a156;

import irvine.oeis.a001.A001045;
import irvine.oeis.a077.A077957;
import irvine.oeis.triangle.OuterProductTriangle;

/**
 * A156667 Triangle read by rows, A156663 * (A001045 * 0^(n-k)).
 * @author Gregory Morse
 */
public class A156667 extends OuterProductTriangle {

  /** Construct the sequence. */
  public A156667() {
    super(0, new A077957(), new A001045().skip(1).prepend(1));
  }
}
