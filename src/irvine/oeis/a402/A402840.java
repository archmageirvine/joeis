package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.a107.A107286;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A402840 a(n) = n/A107286(n) - A107286(n) = abs(n/A020639(n) - A020639(n)).
 * @author Sean A. Irvine
 */
public class A402840 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A402840() {
    super(1, new A107286().skip(), (n, k) -> Z.valueOf(n).divide(k).subtract(k));
  }
}

