package irvine.oeis.a217;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a160.A160914;

/**
 * A217923 F-block elements for Janet periodic table.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A217923 extends FiniteSequence {

  /** Construct the sequence. */
  public A217923() {
    super(1, FINITE, new Z[0]);
    final A160914 seq = new A160914(3);
    for (int k = 0; k < 2 * 14; ++k) {
      add(seq.next());
    }
  }
}
