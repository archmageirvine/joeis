package irvine.oeis.a155;

import irvine.oeis.a000.A000045;
import irvine.oeis.a000.A000129;
import irvine.oeis.triangle.OuterProductTriangle;

/**
 * A155002 Triangle read by rows, A104762 * (A000129 * 0^(n-k)).
 * @author Gregory Morse
 */
public class A155002 extends OuterProductTriangle {

  /** Construct the sequence. */
  public A155002() {
    super(1, new A000045().skip(1), new A000129().skip(1).prepend(1));
  }
}
