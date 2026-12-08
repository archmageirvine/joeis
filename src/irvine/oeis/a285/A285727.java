package irvine.oeis.a285;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a252.A252463;

/**
 * A285727 a(1) = a(2) = 0, and for n &gt; 2, a(n) = A252463(A252463(n)).
 * @author Gregory Morse
 */
public class A285727 extends CachedSequence {

  /** Construct the sequence. */
  public A285727() {
    this(new A252463());
  }

  private A285727(final A252463 parent) {
    super(1, n -> n.compareTo(Z.TWO) <= 0 ? Z.ZERO : parent.a(parent.a(n)));
  }
}
