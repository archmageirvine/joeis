package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a079.A079559;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A256992 Position of n in either of the complementary sequences, A005187 or A055938: a(n) = A213714(n) + A234017(n).
 * @author Gregory Morse
 */
public class A256992 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A256992() {
    super(1, (self, n) -> self.s(0).isOne() ? self.s(1).subtract(1) : Z.valueOf(n + 1).subtract(self.s(1)), "",
      new A079559(), new PartialSumSequence(new A079559()));
  }
}
