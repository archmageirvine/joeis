package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a377.A377091;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A380268 a(n) is the number of positive values minus the number of negative values in the set {A377091(k), k = 0..n}.
 * 0..n}.
 * @author Gregory Morse
 */
public class A380268 extends PartialSumSequence {

  /** Construct the sequence. */
  public A380268() {
    super(0, new SimpleTransformSequence(new A377091(), k -> Z.valueOf(k.signum())));
  }
}
