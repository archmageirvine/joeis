package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A087849 a(n) = a(a(a(n-1))) + abs(2*a(n-1)-n) starting with 1,1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A087849 extends FiniteSequence {

  /** Construct the sequence. */
  public A087849() {
    super(1, FINITE, 1, 1);
    Z t = Z.ONE;
    while (t.compareTo(size()) <= 0) {
      t = a(a(t)).add(t.multiply2().subtract(size() + 1).abs());
      add(t);
    }
  }
}
