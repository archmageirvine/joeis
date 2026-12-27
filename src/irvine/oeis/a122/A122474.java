package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A122474 To find the next term, multiply the number obtained by reading the even digits in order by the number obtained by reading the odd digits in order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A122474 extends FiniteSequence {

  /** Construct the sequence. */
  public A122474() {
    super(1, FINITE, new Z[0]);
    int n = 237169;
    while (n > 0) {
      add(Z.valueOf(n));
      final int[] parts = new int[2];
      for (final char c : Integer.toString(n).toCharArray()) {
        final int d = c - '0';
        parts[d & 1] = 10 * parts[d & 1] + d;
      }
      n = parts[0] * parts[1];
    }
  }
}
