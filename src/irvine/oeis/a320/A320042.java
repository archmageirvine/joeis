package irvine.oeis.a320;

import irvine.math.z.Z;
import irvine.oeis.a000.A000523;
import irvine.oeis.a092.A092339;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A320042 a(n) = a(floor(n/2)) + (-1)^(n*(n+1)/2) with a(1)=0.
 * @author Gregory Morse
 */
public class A320042 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A320042() {
    super(1, (n, s) -> Z.valueOf(2).multiply(s[1].a(n)).subtract(s[0].a(n)),
      source(1, new A000523()), source(0, new A092339()));
  }
}
