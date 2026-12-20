package irvine.oeis.a063;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A063894 Start with x, y; then concatenate each word in turn with all preceding words, getting x y xy xxy yxy xxxy yxxy xyxxy ...; sequence gives number of words of length n. Also binary trees by degree: x y (x,y) (x,(x,y)) (y,(x,y)) (x,(x,(x,y))) (y,(x,(x,y))) ((x,y),(x,(x,y)))...
 * @author Sean A. Irvine
 */
public class A063894 extends CachedSequence {

  /** Construct the sequence. */
  public A063894() {
    super(1, Integer.class, (self, n) -> {
      if (n == 1) {
        return Z.TWO;
      }
      final Z sum = Integers.SINGLETON.sum(1, (n - 1) / 2, k -> self.a(k).multiply(self.a(n - k)));
      return (n & 1) == 0 ? sum.add(self.a(n / 2).subtract(1).multiply(self.a(n / 2)).divide2()) : sum;
    });
  }
}
