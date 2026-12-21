package irvine.oeis.a141;

import irvine.oeis.a000.A000142;
import irvine.oeis.a003.A003319;
import irvine.oeis.triangle.OuterProductTriangle;

/**
 * A141476 Triangle T(n,k) = A000142(n-k)*A003319(k+1) read by rows.
 * @author Gregory Morse
 */
public class A141476 extends OuterProductTriangle {

  /** Construct the sequence. */
  public A141476() {
    super(0, new A000142(), new A003319().skip(1));
  }
}
