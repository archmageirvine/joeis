package irvine.oeis.a402;

import irvine.oeis.a034.A034444;
import irvine.oeis.a063.A063659;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A402704 Number of numbers k &lt; n not dividing n such that gcd(k,n) is squarefree.
 * @author Gregory Morse
 */
public class A402704 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A402704() {
    super(1, (self, n) -> self.s(0).subtract(self.s(1)), "", new A063659(), new A034444());
  }
}
