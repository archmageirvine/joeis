package irvine.oeis.a135;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A135472 Shortest and lexicographically earliest string of decimal digits with property that when made into cycle every pair of digits from 0,0 to 9,9 can be seen exactly once.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A135472 extends FiniteSequence {

  /** Construct the sequence. */
  public A135472() {
    super(1, FINITE, new Z[0]);
    // Concatenate the Lyndon words whose lengths divide 2, in lexicographic order.
    for (int i = 0; i < 10; ++i) {
      add(Z.valueOf(i));
      for (int j = i + 1; j < 10; ++j) {
        add(Z.valueOf(i));
        add(Z.valueOf(j));
      }
    }
  }
}
