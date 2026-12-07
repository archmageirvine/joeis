package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a323.A323345;

/**
 * A330889 a(n) is the total number of parts in all partitions of n into consecutive parts that differ by 3.
 * @author Gregory Morse
 */
public class A330889 extends LambdaSequence {

  /** Construct the sequence. */
  public A330889() {
    super(1, n -> Z.valueOf(A323345.count(n, 3, true)));
  }
}
