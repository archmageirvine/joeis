package irvine.oeis.a387;

import irvine.oeis.DirectSequence;
import irvine.oeis.a023.A023196;
import irvine.oeis.a337.A337541;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A387708 a(n) = A337541(A023196(n)), where A337541 is the number of divisors d of n for which sigma(A003961(d)) &gt;= 2*sigma(d), and A023196 lists the nondeficient numbers, numbers k such that sigma(k) &gt;= 2*k.
 * @author Gregory Morse
 */
public class A387708 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A387708() {
    super(1, new A023196(), DirectSequence.create(1, new A337541())::a);
  }
}
