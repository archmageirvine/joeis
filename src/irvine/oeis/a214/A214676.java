package irvine.oeis.a214;

import irvine.math.z.Z;
import irvine.oeis.BijectiveNumeration;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A214676 A(n,k) is n represented in bijective base-k numeration; square array A(n,k), n&gt;=1, k&gt;=1, read by antidiagonals.
 * @author Gregory Morse
 */
public class A214676 extends UpperLeftTriangle {

  @Override
  public Z matrixElement(final int n, final int k) {
    return BijectiveNumeration.encode(Z.valueOf(n), k);
  }

  /** Construct the sequence. */
  public A214676() {
    super(1);
  }
}
