package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.a371.CollatzBinaryExpansion;
import irvine.oeis.a371.CollatzExpansionArray;

/**
 * A372560 Array read by upward antidiagonals: A(n, k) = A371094(A(n-1, k)) for n &gt; 1, k &gt;= 1; A(1, k) = A372443(k-1).
 * @author Gregory Morse
 */
public class A372560 extends CollatzExpansionArray {

  /** Construct the sequence. */
  public A372560() {
    super(k -> {
      Z seed = Z.valueOf(27);
      for (int j = 1; j < k; ++j) {
        seed = CollatzBinaryExpansion.reduce(seed);
      }
      return seed;
    }, Mode.VALUE);
  }
}
