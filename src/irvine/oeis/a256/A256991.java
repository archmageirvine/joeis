package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a079.A079559;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A256991 If A079559(n) = 1, a(n) = A213714(n) - 1, otherwise a(n) = A234017(n).
 * @author Gregory Morse
 */
public class A256991 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A256991() {
    super(1, (self, n) -> self.s(0).isOne() ? self.s(1).subtract(2) : Z.valueOf(n + 1).subtract(self.s(1)), "",
      new A079559(), new PartialSumSequence(new A079559()));
  }
}
