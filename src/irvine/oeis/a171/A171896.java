package irvine.oeis.a171;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a181.A181391;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A171896 Number of 0's in first n terms of Van Eck's sequence (A181391).
 * @author Gregory Morse
 */
public class A171896 extends PartialSumSequence {

  /** Construct the sequence. */
  public A171896() {
    super(1, new SimpleTransformSequence(new A181391(), k -> k.isZero() ? Z.ONE : Z.ZERO));
  }
}
