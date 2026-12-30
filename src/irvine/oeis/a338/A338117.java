package irvine.oeis.a338;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A338117 Number of partitions of n into two parts (s,t) such that (t-s) | n, where s &lt; t.
 * @author Gregory Morse
 */
public class A338117 extends LambdaSequence {

  /** Construct the sequence. */
  public A338117() {
    super(1, n -> Functions.SIGMA0.z((n & 1) == 0 ? n / 2 : n).subtract(1));
  }
}
