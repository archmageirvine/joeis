package irvine.oeis.a261;

import irvine.oeis.a070.A070319;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A261104 a(0)=0; for n &gt;= 1, a(n) = 1 + a(n-A070319(n)), where A070319(n) is the maximum value for A000005 (number of divisors) in range 1 .. n.
 * @author Gregory Morse
 */
public class A261104 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A261104() {
    super(0, (self, n) -> self.a(n - self.s(0).intValueExact()).add(1), "0", new A070319());
  }
}
