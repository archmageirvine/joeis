package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A277814 a(n) = number of zeros in A277815[0..n].
 * @author Gregory Morse
 */
public class A277814 extends PartialSumSequence {

  /** Construct the sequence. */
  public A277814() {
    super(0, new SimpleTransformSequence(0, new A277815(), (n, v) -> n > 0 && v.isZero() ? Z.ONE : Z.ZERO));
  }
}
