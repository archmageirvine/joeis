package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A402828 a(n) = p(29*n + 23), where p(k) is the number of partitions of k.
 * @author Gregory Morse
 */
public class A402828 extends LambdaSequence {

  /** Construct the sequence. */
  public A402828() {
    super(0, n -> Functions.PARTITIONS.z(29L * n + 23));
  }
}
