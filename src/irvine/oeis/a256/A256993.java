package irvine.oeis.a256;

import irvine.oeis.transform.MultiTransformSequence;

/**
 * A256993 a(1) = 0; for n &gt; 1, a(n) = 1 + a(A256992(n)).
 * @author Gregory Morse
 */
public class A256993 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A256993() {
    super(1, (self, n) -> self.a(self.s(0).longValueExact()).add(1), "0", new A256992());
  }
}
