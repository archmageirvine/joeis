package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A402929 allocated for Karan Sharma.
 * @author Gregory Morse
 */
public class A402929 extends LambdaSequence {

  /** Construct the sequence. */
  public A402929() {
    super(0, n -> Functions.PARTITIONS.z(289L * n + 277));
  }
}
