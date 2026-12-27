package irvine.oeis.a093;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A093902 Absolute differences of adjacent entries in triangle A093899, alternately vertical and horizontal.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A093902 extends FiniteSequence {

  /** Construct the sequence. */
  public A093902() {
    super(1, FINITE, new Z[0]);
    final A093899 seq = new A093899();
    int index = 1;
    for (int n = 2; index < seq.size(); ++n) {
      for (int k = 1; k <= n && index < seq.size(); ++k) {
        final Z t = seq.a(++index);
        if (k > 1) {
          add(t.subtract(seq.a(index - 1)).abs());
        }
        if (k < n) {
          add(t.subtract(seq.a(index - n + 1)).abs());
        }
      }
    }
  }
}
