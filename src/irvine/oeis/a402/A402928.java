package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A402928 a(n) = p(125*n + 99)/125, where p(k) is the number of partitions of k.
 * @author Gregory Morse
 */
public class A402928 extends LambdaSequence {

  /** Construct the sequence. */
  public A402928() {
    super(0, n -> Functions.PARTITIONS.z(125L * n + 99).divide(125));
  }
}
