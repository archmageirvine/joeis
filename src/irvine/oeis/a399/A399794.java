package irvine.oeis.a399;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A399794 a(n) = p(169*n + 162), where p(k) is the number of partitions of k.
 * @author Gregory Morse
 */
public class A399794 extends LambdaSequence {

  /** Construct the sequence. */
  public A399794() {
    super(0, n -> Functions.PARTITIONS.z(169L * n + 162));
  }
}
