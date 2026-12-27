package irvine.oeis.a285;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a064.A064989;

/**
 * A285712 a(1) = 0, and for n &gt; 1, if n = 3k-1, then a(n) = k, otherwise a(n) = (A064216(n)+1)/2.
 * @author Gregory Morse
 */
public class A285712 extends CachedSequence {

  /** Construct the sequence. */
  public A285712() {
    this(new A064989());
  }

  private A285712(final A064989 shift) {
    super(1, n -> {
      if (n.isOne()) {
        return Z.ZERO;
      }
      return n.mod(3) == 2 ? n.add(1).divide(3) : shift.a(n.multiply2().subtract(1)).add(1).divide2();
    });
  }
}
