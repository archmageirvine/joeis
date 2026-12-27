package irvine.oeis.a082;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.triangle.Triangle;

/**
 * A082858 Array A(x,y): the greatest common subtree (intersect) of the binary trees x and y, (x,y) running as (0,0),(1,0),(0,1),(2,0),(1,1),(0,2) and each index referring to a binary tree encoded by A014486(j).
 * @author Gregory Morse
 */
public class A082858 extends Triangle {

  private final DirectSequence mCode = DirectSequence.create(new A082856());
  private final A082857 mRank = new A082857();

  protected Z combine(final Z x, final Z y) {
    return x.and(y);
  }

  protected int first(final int n, final int k) {
    return n - k;
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mRank.rank(combine(mCode.a(first(n, k)), mCode.a(k)));
  }
}
