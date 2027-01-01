package irvine.oeis.a319;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319070 a(n) is the area of the surface made of the rectangles with vertices (d, n/d), (D, n/d), (D, n/D), (d, n/D) for all (d, D), pair of consecutive divisors of n.
 * @author Gregory Morse
 */
public class A319070 extends LambdaSequence {

  /** Construct the sequence. */
  public A319070() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      Z area = Z.ZERO;
      for (int k = 1; k < d.length; ++k) {
        area = area.add(d[k].subtract(d[k - 1]).multiply(d[d.length - k].subtract(d[d.length - k - 1])));
      }
      return area;
    });
  }
}
