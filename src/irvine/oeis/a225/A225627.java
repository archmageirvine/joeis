package irvine.oeis.a225;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000793;

/**
 * A225627 a(n) = lcm(A000793(n),p1,p2,...,pk) for such a partition {p1+p2+...+pk} of n that maximizes this value among all partitions of n.
 * @author Gregory Morse
 */
public class A225627 extends Sequence0 {

  private final Sequence mSource;
  private int mN = -1;

  protected A225627(final Sequence source) {
    mSource = source;
  }

  /** Construct the sequence. */
  public A225627() {
    this(new A000793());
  }

  @Override
  public Z next() {
    final Z seed = mSource.next();
    return ++mN == 0 ? Z.ONE : IntegerPartition.iterate(mN, seed, (best, p) -> best.max(seed.lcm(Functions.LCM.z(p))));
  }
}
