package irvine.oeis.a182;

import java.util.Arrays;

import irvine.math.partition.IntegerPartition;
import irvine.math.partition.Kostka;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A182395 Column sums of an infinite Kostka matrix.
 * @author Gregory Morse
 */
public class A182395 extends Sequence1 {

  private final Kostka mKostka = new Kostka();
  private int mN = 0;
  private IntegerPartition mParts = new IntegerPartition(0);

  @Override
  public Z next() {
    int[] p = mParts.next();
    if (p == null) {
      mParts = new IntegerPartition(++mN);
      p = mParts.next();
    }
    // A row sum at least as large as all the others combined can grow
    // further only by increasing its diagonal entry.
    final int[] weight = Arrays.copyOf(p, p.length + 1);
    weight[p.length] = mN;
    return mKostka.columnSum(weight);
  }
}
