package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A402929 a(n) = p(289*n + 277), where p(k) is the number of partitions of k.
 * @author Gregory Morse
 */
public class A402929 extends LambdaSequence {

  /** Construct the sequence. */
  public A402929() {
    super(0, n -> Functions.PARTITIONS.z(289L * n + 277));
  }
}
