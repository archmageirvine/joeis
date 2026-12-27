package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a320.A320486;

/**
 * A321008 a(1)=1; thereafter a(n) is obtained by applying Eric Angelini's remove-repeated-digits map, x-&gt;A320486(x), to n*a(n-1), stopping when 0 is reached.
 * @author Georg Fischer, Gregory Morse
 */
public class A321008 extends FiniteSequence {

  A321008(final int start) {
    super(1, FINITE, new Z[0]);
    final A320486 remove = new A320486();
    Z t = Z.valueOf(start);
    add(t);
    for (int n = 2; !t.isZero(); ++n) {
      t = remove.a(t.multiply(n));
      add(t);
    }
  }

  /** Construct the sequence. */
  public A321008() {
    this(1);
  }
}
