package irvine.oeis.a103;
// manually 2026-12-01/filtraf at 2026-12-01 

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.a102.A102370;
import irvine.oeis.transform.FilterTransformSequence;

/**
 * A103543 Consider those values of k for which A102370(k) = k: 0, 4, 8, 16, 20, 24, 32, 36, 40, 48, 52, 56, 64, ... and divide by 4: 0, 1, 2, 4, 5, 6, 8, 9, 10, 12, 13, 14, 16, 17, 18, 20, 21, 22, 24, ...; sequence gives missing numbers.
 * @author Georg Fischer
 */
public class A103543 extends ComplementSequence {

  /** Construct the sequence. */
  public A103543() {
    super(1, Z.ZERO, new FilterTransformSequence(0, (self, n) -> self.s(0).equals(Z.valueOf(n)) ? self.s(0).divide(4) : null, "", new A102370()));
  }
}
