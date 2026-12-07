package irvine.oeis.a087;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006512;

/**
 * A087699 Greater twin prime p such that 2^p-1 is composite.
 * @author Sean A. Irvine
 */
public class A087699 extends FilterSequence {

  /** Construct the sequence. */
  public A087699() {
    super(1, new A006512(), p -> Predicates.COMPOSITE.is(Z.TWO.pow(p).subtract(1)));
  }
}
