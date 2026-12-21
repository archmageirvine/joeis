package irvine.oeis.a293;

import irvine.math.function.Functions;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A293233 a(1) = 1; and for n &gt; 1, a(n) = mu(n) * a(floor(n/2)), where mu is the Moebius function A008683.
 * @author Gregory Morse
 */
public class A293233 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A293233() {
    super(1, new long[] {1}, (n, a) -> a.apply(n / 2).multiply(Functions.MOBIUS.z(n)));
  }
}
