package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.DifferenceSequence;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A163534
 * @author Gregory Morse
 */
public class A163534 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A163534() {
    super(1, (self, n) -> self.s(0).add(self.s(1)).add(self.s(1).abs()).add(3).and(Z.THREE),
      "", new DifferenceSequence(1, new A163528()), new DifferenceSequence(1, new A163529()));
  }
}
