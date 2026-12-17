package irvine.oeis.a402;

import irvine.oeis.UnionSequence;
import irvine.oeis.a038.A038847;
import irvine.oeis.a038.A038849;

/**
 * A402911 Positive integers that are both a difference of two positive squares (cf. A024352) and a difference of two positive cubes (cf. A181123).
 * @author Sean A. Irvine
 */
public class A402911 extends UnionSequence {

  /** Construct the sequence. */
  public A402911() {
    super(1, new A038847(), new A038849());
  }
}

