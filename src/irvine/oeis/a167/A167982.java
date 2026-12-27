package irvine.oeis.a167;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A167982 Number of n-cycles on the graph of the regular 16-cell, 3 &lt;= n &lt;= 8.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A167982 extends FiniteSequence {

  /** Construct the sequence. */
  public A167982() {
    super(3, FINITE, new Z[0]);
    final A167986 triangle = new A167986();
    triangle.skip(6);
    for (int k = 3; k <= 8; ++k) {
      add(triangle.next());
    }
  }
}
