package irvine.oeis.a334;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A334684 a(n) is the least number that can be reached starting from n and iterating the nondeterministic map x -&gt; x/d where d is a proper divisor of x whose decimal representation appears in that of x.
 * @author Gregory Morse
 */
public class A334684 extends CachedSequence {

  /** Construct the sequence. */
  public A334684() {
    super(1);
  }

  @Override
  protected Z compute(final Z n) {
    final String word = n.toString();
    Z res = n;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!d.isOne() && !d.equals(n) && word.contains(d.toString())) {
        res = res.min(a(n.divide(d)));
      }
    }
    return res;
  }
}
