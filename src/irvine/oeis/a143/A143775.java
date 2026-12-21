package irvine.oeis.a143;

import irvine.oeis.a125.A125653;
import irvine.oeis.triangle.ColumnScaledEigentriangle;

/**
 * A143775 Eigentriangle of triangle A125653.
 * @author Gregory Morse
 */
public class A143775 extends ColumnScaledEigentriangle {

  /** Construct the sequence. */
  public A143775() {
    super(1, new A125653());
  }
}
