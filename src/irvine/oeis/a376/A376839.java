package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.a372.A372368;

/**
 * A376839 a(1) = 1. For n &gt; 1 if A007947(a(n-1)) is in A002110, a(n) is the smallest prime not already a term. Otherwise a(n) is the least novel multiple of the smallest non divisor prime of a(n-1).
 * @author Gregory Morse
 */
public class A376839 extends A372368 {

  @Override
  protected Z factor(final Z n, final Z greatest, final Z missing) {
    return missing;
  }
}
