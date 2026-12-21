package irvine.oeis.a353;

import irvine.math.z.Z;

/**
 * A353843 Irregular triangle read by rows where T(n,k) is the number of integer partitions of n with partition run-sum trajectory ending in a partition of length k. All zeros removed.
 * @author Gregory Morse
 */
public class A353843 extends A353846 {

  /** Construct the sequence. */
  public A353843() {
    super(false);
  }

  @Override
  public Z next() {
    Z t;
    do {
      t = super.next();
    } while (t.isZero());
    return t;
  }
}
