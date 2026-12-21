package irvine.oeis.a143;

import irvine.oeis.a130.A130595;
import irvine.oeis.triangle.ColumnScaledEigentriangle;

/**
 * A143987 Eigentriangle of (A007318)^(-1); row sums = A014182, exp(1-x-exp(-x)).
 * @author Gregory Morse
 */
public class A143987 extends ColumnScaledEigentriangle {

  /** Construct the sequence. */
  public A143987() {
    super(0, new A130595());
  }
}
