package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a273.A273672;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A355090 Square array A(n, k), n &gt;= 0, k &gt; 0, read by antidiagonals upwards; A(n, k) is the unique m such that n/k = fusc(m)/fusc(m+1) (where fusc is Stern's diatomic series A002487).
 * @author Gregory Morse
 */
public class A355090 extends LambdaTriangle {

  /**
   * Position of a nonnegative rational in the Calkin-Wilf enumeration.
   * @param num numerator
   * @param den positive denominator
   * @return index starting at zero
   */
  public static Z index(final Z num, final Z den) {
    // Reverse the Stern-Brocot path, retaining the leading bit.
    return num.isZero() ? Z.ZERO : Functions.REVERSE.z(2, A273672.position(num, den).multiply2().add(1)).divide2();
  }

  /** Construct the sequence. */
  public A355090() {
    super(0, (n, k) -> index(Z.valueOf(n - k), Z.valueOf(k + 1)));
  }
}
