package irvine.oeis.a283;

import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A283207 a(n) = a(floor(n/a(n-1))) + a(floor(n/a(n-2))) with a(1) = a(2) = 2.
 * @author Gregory Morse
 */
public class A283207 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A283207() {
    super(1, new long[] {2, 2}, (n, a) -> a.apply(Z.valueOf(n).divide(a.apply(n - 1)).longValueExact())
            .add(a.apply(Z.valueOf(n).divide(a.apply(n - 2)).longValueExact())));
  }
}
