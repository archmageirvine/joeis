package irvine.oeis.a268;

import irvine.math.z.Z;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A268672 a(n) =  n - A268395(n).
 * @author Gregory Morse
 */
public class A268672 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A268672() {
    super(0, (n, s) -> Z.valueOf(n).subtract(s[0].a(n)),
      source(0, new A268395()));
  }
}
