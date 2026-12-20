package irvine.oeis.a281;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A281097 Number of group homomorphisms S_3 -&gt; S_n, where S_n denotes the symmetric group on n letters.
 * @author Gregory Morse
 */
public class A281097 extends CachedSequence {

  /** Construct the sequence. */
  public A281097() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    // The orbit containing the distinguished label has size 1, 2, 3 or 6.
    Z total = a(n - 1);
    if (n >= 2) {
      total = total.add(a(n - 2).multiply(n - 1));
    }
    if (n >= 3) {
      total = total.add(Binomial.binomial(n - 1, 2).multiply(6).multiply(a(n - 3)));
    }
    if (n >= 6) {
      total = total.add(Binomial.binomial(n - 1, 5).multiply(120).multiply(a(n - 6)));
    }
    return total;
  }
}
