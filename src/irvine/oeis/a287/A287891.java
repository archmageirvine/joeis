package irvine.oeis.a287;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.EulerTransform;

/**
 * A287891 Number of rooted unlabeled 4-cactus graphs on 3n+1 nodes.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A287891 extends Sequence0 {

  private final List<Z> mG = new ArrayList<>();
  private final List<Z> mSquare = new ArrayList<>();
  private final EulerTransform mEuler = new EulerTransform(0, new LambdaSequence(1, this::block), 1);

  private Z block(final long degree) {
    // At a fixed root of a four-cycle, reflection interchanges two of
    // the three remaining vertices. The block adds one to the index.
    final int n = Math.toIntExact(degree) - 1;
    Z ordinary = Z.ZERO;
    Z reflected = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      ordinary = ordinary.add(mG.get(k).multiply(mSquare.get(n - k)));
      if (2L * k <= n) {
        reflected = reflected.add(mG.get(k).multiply(mG.get(n - 2 * k)));
      }
    }
    return ordinary.add(reflected).divide2();
  }

  @Override
  public Z next() {
    final int n = mG.size();
    final Z result = mEuler.next();
    mG.add(result);
    Z square = Z.ZERO;
    for (int k = 0; k < n - k; ++k) {
      square = square.add(mG.get(k).multiply(mG.get(n - k)));
    }
    square = square.multiply2();
    if ((n & 1) == 0) {
      square = square.add(mG.get(n / 2).square());
    }
    mSquare.add(square);
    return result;
  }
}
