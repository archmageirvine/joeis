package irvine.oeis.a402;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.InvertTransform;

/**
 * A402331 A(n,k) is the total number of k-tuples of Dyck paths of semilength n summed over all sets of paths that touch the x-axis at the same points; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A402331 extends Sequence0 {

  private final List<Sequence> mColumns = new ArrayList<>();
  private int mK = -1;

  @Override
  public Z next() {
    if (mK < 0) {
      final int k = mColumns.size();
      // A primitive excursion of semilength n gives C(n-1)^k independent choices.
      mColumns.add(new InvertTransform(0, new LambdaSequence(1, n -> Functions.CATALAN.z(n - 1).pow(k))));
      mK = k;
    }
    return mColumns.get(mK--).next();
  }
}
