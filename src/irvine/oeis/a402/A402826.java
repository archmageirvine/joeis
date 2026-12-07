package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A402826 a(n) = p(19*n + 4), where p(k) is the number of partitions of k.
 * @author Gregory Morse
 */
public class A402826 extends LambdaSequence {

  /** Construct the sequence. */
  public A402826() {
    super(0, n -> Functions.PARTITIONS.z(19L * n + 4));
  }
}
