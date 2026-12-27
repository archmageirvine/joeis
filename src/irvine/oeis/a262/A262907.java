package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A262907 a(n) = number of steps needed to reach a fixed point when starting with k = n, and repeatedly replacing k with k - A262904(k).
 * @author Gregory Morse
 */
public class A262907 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A262907() {
    super(0, (self, n) -> self.s(0).equals(Z.valueOf(n)) ? Z.ZERO : self.a(self.s(0).intValueExact()).add(1), "0", new A262906());
  }
}
