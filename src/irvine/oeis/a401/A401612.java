package irvine.oeis.a401;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A401612 a(n) = p(125*n + 99), where p(k) is the number of partitions of k.
 * @author Gregory Morse
 */
public class A401612 extends LambdaSequence {

  /** Construct the sequence. */
  public A401612() {
    super(0, n -> Functions.PARTITIONS.z(125L * n + 99));
  }
}
