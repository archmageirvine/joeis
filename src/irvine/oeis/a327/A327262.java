package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a323.A323345;

/**
 * A327262 a(n) is the sum of all parts of all partitions of n into consecutive parts that differ by 4.
 * @author Gregory Morse
 */
public class A327262 extends LambdaSequence {

  /** Construct the sequence. */
  public A327262() {
    super(1, n -> Z.valueOf(A323345.count(n, 4, false)).multiply(n));
  }
}
