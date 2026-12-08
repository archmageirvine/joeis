package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a323.A323345;

/**
 * A334464 a(n) is the total number of parts in all partitions of n into consecutive parts that differ by 4.
 * @author Gregory Morse
 */
public class A334464 extends LambdaSequence {

  /** Construct the sequence. */
  public A334464() {
    super(1, n -> Z.valueOf(A323345.count(n, 4, true)));
  }
}
