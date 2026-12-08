package irvine.oeis.a284;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a323.A323345;

/**
 * A284475 Total number of parts in all partitions of n into equal parts, minus the total number of parts in all partitions of n into consecutive parts.
 * partitions of n into consecutive parts.
 * @author Gregory Morse
 */
public class A284475 extends LambdaSequence {

  /** Construct the sequence. */
  public A284475() {
    super(1, n -> Functions.SIGMA1.z(n).subtract(A323345.count(n, 1, true)));
  }
}
