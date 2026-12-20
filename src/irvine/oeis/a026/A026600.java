package irvine.oeis.a026;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A026600 a(n) is the n-th letter of the infinite word generated from w(1)=1 inductively by w(n)=JUXTAPOSITION{w(n-1),w'(n-1),w"(n-1)}, where w(k) becomes w'(k) by the cyclic permutation 1-&gt;2-&gt;3-&gt;1 and w"(k) = (w')'(k).
 * @author Sean A. Irvine
 */
public class A026600 extends Sequence1 {

  private long mN = -1;

  // Each ternary digit rotates the letter by its value.
  static Z letter(final long k) {
    return Z.valueOf(1 + Functions.DIGIT_SUM.i(3, k) % 3);
  }

  @Override
  public Z next() {
    return letter(++mN);
  }
}
