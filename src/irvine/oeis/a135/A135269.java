package irvine.oeis.a135;

import irvine.oeis.FiniteSequence;
import irvine.oeis.a038.A038207;

/**
 * A135269 Row 5 of A038207.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A135269 extends FiniteSequence {

  protected A135269(final int n) {
    final A038207 triangle = new A038207();
    triangle.skip(n * (n + 1) / 2);
    for (int k = 0; k <= n; ++k) {
      add(triangle.next());
    }
  }

  /** Construct the sequence. */
  public A135269() {
    this(5);
  }
}
