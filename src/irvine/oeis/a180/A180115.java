package irvine.oeis.a180;
// manually 2026-11-30/multraf at 2026-11-30 

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a008.A008619;
import irvine.oeis.a109.A109613;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A180115 A109613(n)-fold concatenation of A008619(n).
 * @author Georg Fischer
 */
public class A180115 extends PrependSequence {

  /** Construct the sequence. */
  public A180115() {
    super(1, new MultiTransformSequence(1, (self, n) ->
      new Z(self.s(1).toString().repeat(self.s(0).intValueExact())), "", new A109613().skip(1), new A008619()), 1);
  }
}
