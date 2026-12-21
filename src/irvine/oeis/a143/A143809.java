package irvine.oeis.a143;

import irvine.oeis.a054.A054525;
import irvine.oeis.triangle.ColumnScaledEigentriangle;

/**
 * A143809 Eigentriangle of the Mobius transform, (A054525).
 * @author Gregory Morse
 */
public class A143809 extends ColumnScaledEigentriangle {

  /** Construct the sequence. */
  public A143809() {
    super(1, new A054525());
  }
}
