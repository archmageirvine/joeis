package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A402827 a(n) = p(23*n + 1), where p(k) is the number of partitions of k.
 * @author Gregory Morse
 */
public class A402827 extends LambdaSequence {

  /** Construct the sequence. */
  public A402827() {
    super(0, n -> Functions.PARTITIONS.z(23L * n + 1));
  }
}
