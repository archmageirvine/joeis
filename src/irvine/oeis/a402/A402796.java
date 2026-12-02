package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A402796 a(n) = p(13*n + 6), where p(k) is the number of partitions of k.
 * @author Gregory Morse
 */
public class A402796 extends LambdaSequence {

  /** Construct the sequence. */
  public A402796() {
    super(0, n -> Functions.PARTITIONS.z(13L * n + 6));
  }
}
