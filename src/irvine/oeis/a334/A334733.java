package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a323.A323345;

/**
 * A334733 a(n) is the sum of all parts of all partitions of n into consecutive parts that differ by 5.
 * @author Gregory Morse
 */
public class A334733 extends LambdaSequence {

  /** Construct the sequence. */
  public A334733() {
    super(1, n -> Z.valueOf(A323345.count(n, 5, false)).multiply(n));
  }
}
