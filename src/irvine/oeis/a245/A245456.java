package irvine.oeis.a245;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A245456 Index of least Fibonacci number congruent to n mod 100.
 * @author Georg Fischer, Gregory Morse
 */
public class A245456 extends FiniteSequence {

  /** Construct the sequence. */
  public A245456() {
    super(0, FINITE, new Z[0]);
    final Z[] first = new Z[100];
    int a = 0;
    int b = 1;
    int k = 0;
    do {
      if (first[a] == null) {
        first[a] = Z.valueOf(k);
      }
      final int c = (a + b) % 100;
      a = b;
      b = c;
      ++k;
    } while (a != 0 || b != 1);
    for (final Z index : first) {
      add(index);
    }
  }
}
