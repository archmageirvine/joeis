package irvine.oeis.a284;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A284823 Array read by antidiagonals: T(n,k) = number of primitive (aperiodic) palindromes of length n using a maximum of k different symbols (n &gt;= 1, k &gt;= 1).
 * @author Gregory Morse
 */
public class A284823 extends UpperLeftTriangle {

  @Override
  public Z matrixElement(final int n, final int k) {
    return Integers.SINGLETON.sumdiv(n, d -> Z.valueOf(k).pow((d + 1) / 2).multiply(Functions.MOBIUS.i(n / d)));
  }

  /** Construct the sequence. */
  public A284823() {
    super(1);
  }
}
