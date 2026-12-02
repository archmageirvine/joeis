package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A402824 a(n) = p(17*n + 5), where p(k) is the number of partitions of k.
 * @author Gregory Morse
 */
public class A402824 extends LambdaSequence {

  /** Construct the sequence. */
  public A402824() {
    super(0, n -> Functions.PARTITIONS.z(17L * n + 5));
  }
}
