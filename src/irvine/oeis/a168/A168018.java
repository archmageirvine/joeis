package irvine.oeis.a168;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A168018 Triangle read by rows in which row n lists the number of partitions of n into parts divisible by d, where d is a divisor of n.
 * d is a divisor of n.
 * @author Gregory Morse
 */
public class A168018 extends Sequence1 {

  /** Construct the sequence. */
  public A168018() {
    super();
  }

  private long mN = 0;
  private Z[] mDivisors = new Z[0];
  private int mIndex = 0;

  @Override
  public Z next() {
    if (mIndex == 0) {
      mDivisors = Jaguar.factor(++mN).divisorsSorted();
      mIndex = mDivisors.length;
    }
    return Functions.PARTITIONS.z(mDivisors[--mIndex]);
  }
}
