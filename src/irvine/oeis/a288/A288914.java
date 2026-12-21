package irvine.oeis.a288;

import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A288914 a(1) = 2; a(n) = a(floor(n/a(n-1))) + 1 for n &gt; 1.
 * @author Gregory Morse
 */
public class A288914 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A288914() {
    super(1, new long[] {2}, (n, a) -> a.apply(Z.valueOf(n).divide(a.apply(n - 1)).longValueExact())
            .add(1));
  }
}
