package irvine.oeis.a202;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A202202 T(n,k)=Number of (n+2)X(k+2) binary arrays avoiding patterns 001 and 101 in rows and columns.
 * @author Gregory Morse
 */
public class A202202 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A202202() {
    super(1, 3, 3, -1);
    hasRAM(true);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    // The corner is free, the edge tails are independent, and the interior is a Ferrers diagram.
    return Binomial.binomial((long) m + n - 2, m - 1).multiply(m).multiply(n).multiply2();
  }
}
