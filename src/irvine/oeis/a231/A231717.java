package irvine.oeis.a231;

import irvine.oeis.a219.A219666;
import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A231717 After a(0)=0, a(n) = A231713(A219666(n),A219666(n-1)).
 * @author Gregory Morse
 */
public class A231717 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A231717() {
    super(0, (self, n) -> FactorialBaseDigits.absoluteDistance(self.s(0).longValueExact(), self.s(1).longValueExact()), "0", new A219666(), PREVIOUS);
  }
}
