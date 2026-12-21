package irvine.oeis.a099;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a063.A063524;

/**
 * A099249 Number of numbers not greater than n such that length in binary representation and number of ones are coprime.
 * @author Gregory Morse
 */
public class A099249 extends LambdaSequence {

  /** Construct the sequence. */
  public A099249() {
    this(DirectSequence.forceCreate(0, new A063524()), DirectSequence.forceCreate(1, new A099244()));
  }

  private A099249(final DirectSequence a063524, final DirectSequence a099244) {
    super(1, n -> Integers.SINGLETON.sum(1, n, k -> a063524.a(a099244.a(Z.valueOf(k)))));
  }
}
