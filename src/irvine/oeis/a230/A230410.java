package irvine.oeis.a230;

import irvine.oeis.a219.A219666;
import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A230410 After a(0)=0, a(n) = A230415(A219666(n),A219666(n-1)).
 * @author Gregory Morse
 */
public class A230410 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A230410() {
    super(0, (self, n) -> FactorialBaseDigits.hammingDistance(self.s(0).longValueExact(), self.s(1).longValueExact()), "0", new A219666(), PREVIOUS);
  }
}
