package irvine.oeis.a153;

import irvine.oeis.a000.A000073;
import irvine.oeis.a000.A000931;
import irvine.oeis.triangle.OuterProductTriangle;

/**
 * A153462 Triangle read by rows, = A000931(n-k+3) * (A000073 * 0^(n-k)).
 * @author Gregory Morse
 */
public class A153462 extends OuterProductTriangle {

  /** Construct the sequence. */
  public A153462() {
    super(3, new A000931().skip(3), new A000073().skip(2).prepend(1));
  }
}
