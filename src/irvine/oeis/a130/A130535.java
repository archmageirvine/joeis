package irvine.oeis.a130;

import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A130535 a(0)=a(1)=1; a(n+2) = a(floor((n+1)/a(n+1))) + a(floor(n/a(n))).
 * @author Gregory Morse
 */
public class A130535 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A130535() {
    super(0, new long[] {1, 1}, (n, a) -> a.apply(Z.valueOf(n - 1)
            .divide(a.apply(n - 1)).longValueExact()).add(a.apply(Z.valueOf(n - 2)
            .divide(a.apply(n - 2)).longValueExact())));
  }
}
