package irvine.oeis.a278;

import irvine.math.z.Stirling;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A278987 Array read by antidiagonals downwards: T(b,n) = number of words of length n over an alphabet of size b that are in standard order and which have the property that every letter that appears in the word is repeated.
 * @author Gregory Morse
 */
public class A278987 extends LambdaArray {

  /** Construct the sequence. */
  public A278987() {
    super(1, 1, 1, -1, (b, n) -> {
      Z sum = Z.ZERO;
      for (int k = 1; k <= Math.min(b, n / 2); ++k) {
        sum = sum.add(Stirling.associatedSecondKind(2, n, k));
      }
      return sum;
    });
  }
}
