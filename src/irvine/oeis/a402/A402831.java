package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A402831 a(n) = p(31*n + 22), where p(k) is the number of partitions of k.
 * @author Gregory Morse
 */
public class A402831 extends LambdaSequence {

  /** Construct the sequence. */
  public A402831() {
    super(0, n -> Functions.PARTITIONS.z(31L * n + 22));
  }
}
