package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.triangle.FactorSumTriangle;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A379678 Array read by antidiagonals downward where A(n,k) is the number of finite sets of positive integers &gt; 1 with sum n and product k.
 * @author Gregory Morse
 */
public class A379678 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A379678() {
    super(1, 0, 1, -1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return FactorSumTriangle.count(k, n, false, true);
  }
}
