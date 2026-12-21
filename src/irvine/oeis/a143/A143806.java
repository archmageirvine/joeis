package irvine.oeis.a143;

import irvine.oeis.a130.A130534;
import irvine.oeis.triangle.ColumnScaledEigentriangle;

/**
 * A143806 Eigentriangle of A130534.
 * @author Gregory Morse
 */
public class A143806 extends ColumnScaledEigentriangle {

  /** Construct the sequence. */
  public A143806() {
    super(0, new A130534());
  }
}
