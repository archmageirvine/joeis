package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a160.A160914;

/**
 * A138469 Atomic numbers of p-block elements.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A138469 extends FiniteSequence {

  /** Construct the sequence. */
  public A138469() {
    super(1, FINITE, new Z[0]);
    final A160914 seq = new A160914(1);
    for (int k = 0; k < 6 * 6; ++k) {
      add(seq.next());
    }
  }
}
