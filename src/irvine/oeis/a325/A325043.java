package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.a301.A301988;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A325043 Heinz numbers of integer partitions, with at least three parts, whose product of parts is one fewer than their sum.
 * @author Gregory Morse
 */
public class A325043 extends SimpleTransformSequence {
  /** Construct the sequence. */
  public A325043() {
    super(1, new A301988(), Z::multiply2);
  }
}
