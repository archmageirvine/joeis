package irvine.oeis.a278;

import irvine.math.z.Z;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A278511 Square array constructed from Flavius sieve, shifted version, read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A278511 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A278511() {
    super(1, (n, k) -> {
      if (n == 1) {
        return Z.valueOf(k).multiply2();
      }
      return k == 1 ? A278482.index(n - 1, n - 1).add(1) : A278507.removed(n, k - 1);
    });
  }
}
