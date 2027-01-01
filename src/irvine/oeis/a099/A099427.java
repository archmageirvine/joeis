package irvine.oeis.a099;

import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A099427 a(1) = 1; for n &gt; 1, a(n) = 1 + greatest common divisor of n and a(n-1).
 * @author Gregory Morse
 */
public class A099427 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A099427() {
    super(1, new long[] {1}, (n, earlier) -> earlier.apply(n - 1).gcd(Z.valueOf(n)).add(1));
  }
}
