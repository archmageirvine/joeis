package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A402606 allocated for Jacek Szymkowiak.
 * @author Sean A. Irvine
 */
public class A402606 extends AbstractSequence {

  private long mN = 3;

  /** Construct the sequence. */
  public A402606() {
    super(4);
  }

  @Override
  public Z next() {
    ++mN;
    long d = 0;
    while (true) {
      d += 2;
      for (long p = Functions.NEXT_PRIME.l(d * d - 2 * d); p < d * d - d; p = Functions.NEXT_PRIME.l(p)) {
        boolean ok = true;
        for (long j = 1; j < mN; ++j) {
          if (!Predicates.PRIME.is(p + j * d)) {
            ok = false;
            break;
          }
        }
        if (ok) {
          return Z.valueOf(p);
        }
      }
    }
  }
}
