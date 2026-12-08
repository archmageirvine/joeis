package irvine.oeis.a261;

import irvine.math.z.Z;
import irvine.oeis.ConsecutivePartitionRows;
import irvine.oeis.LambdaSequence;

/**
 * A261348 a(1)=0; a(2)=0; for n&gt;2: a(n) = A237591(n,2) = A237593(n,2).
 * @author Gregory Morse
 */
public class A261348 extends LambdaSequence {

  /** Construct the sequence. */
  public A261348() {
    super(1, n -> ConsecutivePartitionRows.gap(Z.valueOf(n), Z.TWO));
  }
}
