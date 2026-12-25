package irvine.oeis.a205;

import java.util.ArrayList;
import java.util.List;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.recur.ClosedBoundedStepWalks;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A205341 T(n,k)=Number of length n+1 nonnegative integer arrays starting and ending with 0 with adjacent elements unequal but differing by no more than k.
 * @author Gregory Morse
 */
public class A205341 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A205341() {
    super(1, new MemoryFunctionInt2<Z>() {
      private final List<ClosedBoundedStepWalks> mWalks = new ArrayList<>();

      @Override
      protected Z compute(final int n, final int k) {
        while (mWalks.size() < k) {
          mWalks.add(new ClosedBoundedStepWalks(mWalks.size() + 1));
        }
        return mWalks.get(k - 1).next();
      }
    });
  }
}
