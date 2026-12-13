package irvine.oeis.a287;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A287892 Number of unrooted unlabeled 4-cactus graphs on 3n+1 nodes.
 * @author Gregory Morse
 */
public class A287892 extends Sequence0 {

  private final A287891 mRooted = new A287891();
  private final List<Z> mG = new ArrayList<>();
  private final List<Z> mSquare = new ArrayList<>();

  @Override
  public Z next() {
    final Z rooted = mRooted.next();
    final int n = mG.size();
    mG.add(rooted);
    if (n == 0) {
      return rooted;
    }
    final int d = n - 1;
    Z square = Z.ZERO;
    for (int k = 0; k <= d; ++k) {
      square = square.add(mG.get(k).multiply(mG.get(d - k)));
    }
    mSquare.add(square);
    // Coefficients of g(x)^4 and g(x)^2*g(x^2) in the unrooting correction.
    Z fourth = Z.ZERO;
    Z mixed = Z.ZERO;
    for (int k = 0; k <= d; ++k) {
      fourth = fourth.add(mSquare.get(k).multiply(mSquare.get(d - k)));
      if (2L * k <= d) {
        mixed = mixed.add(mG.get(k).multiply(mSquare.get(d - 2 * k)));
      }
    }
    final Z axes = (d & 1) == 0 ? mSquare.get(d / 2).multiply(3) : Z.ZERO;
    final Z rotation = (d & 3) == 0 ? mG.get(d / 4).multiply2() : Z.ZERO;
    return rooted.add(axes.add(rotation).subtract(mixed.multiply2()).subtract(fourth.multiply(3)).divide(8));
  }
}
