package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a360.A360459;

/**
 * A359913 Numbers whose multiset of prime factors has integer median.
 * @author Gregory Morse
 */
public class A359913 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A359913() {
    super(1, 2, new A360459().skip(), Z::isEven);
  }
}
