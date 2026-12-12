package irvine.oeis.a330;

import irvine.oeis.a133.A133049;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A330838 Numbers of the form 2^(2*p)*3*M_p^2, where p &gt; 2 is a Mersenne exponent, A000043, and M_p is the corresponding Mersenne prime, A000668.
 * @author Gregory Morse
 */
public class A330838 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A330838() {
    super(1, (n, s) -> s[1].a(n + 1).multiply(3).multiply(s[0].a(n + 1)),
      source(1, new A133049()), source(1, new A330824()));
  }
}
