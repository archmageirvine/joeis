package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.a038.A038548;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A358670 a(n) = 1 if for all factorizations of n as x*y, the sum x+y is carryfree when the addition is done in the primorial base, otherwise 0.
 * @author Gregory Morse
 */
public class A358670 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A358670() {
    super(1, (self, n) -> self.s(0).equals(self.s(1)) ? Z.ONE : Z.ZERO, "", new A358233(), new A038548());
  }
}
