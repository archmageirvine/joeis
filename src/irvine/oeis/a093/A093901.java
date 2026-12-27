package irvine.oeis.a093;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A093901 Leading diagonal of triangle A093899.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A093901 extends FiniteSequence {

  /** Construct the sequence. */
  public A093901() {
    super(1, FINITE, new Z[0]);
    final A093899 seq = new A093899();
    for (int n = 2, k = 1; k <= seq.size(); k += n++) {
      add(seq.a(k));
    }
  }
}
