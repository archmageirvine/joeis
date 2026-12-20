package irvine.oeis.a067;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A067553 Sum of products of terms in all partitions of n into odd parts.
 * @author Sean A. Irvine
 */
public class A067553 extends LogDerivativeTransform {

  protected A067553(final int offset) {
    this();
    setOffset(offset);
  }

  /** Construct the sequence. */
  public A067553() {
    super(new LambdaSequence(1, n -> Integers.SINGLETON.sumdiv(n, d -> (d & 1) != 0 ? Z.valueOf(d).pow(n / d + 1) : Z.ZERO)));
  }
}
