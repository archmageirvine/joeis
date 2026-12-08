package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a323.A323345;

/**
 * A334732 a(n) is the total number of parts in all partitions of n into consecutive parts that differ by 5.
 * @author Gregory Morse
 */
public class A334732 extends LambdaSequence {

  /** Construct the sequence. */
  public A334732() {
    super(1, n -> Z.valueOf(A323345.count(n, 5, true)));
  }
}
