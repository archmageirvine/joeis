package irvine.oeis.a172;

import irvine.oeis.a008.A008284;
import irvine.oeis.triangle.LambdaTable;

/**
 * A172467 T(n,k) = number of summands in the partitions of n into k parts; a triangular array.
 * @author Gregory Morse
 */
public class A172467 extends LambdaTable {

  /** Construct the sequence. */
  public A172467() {
    this(new A008284());
  }

  private A172467(final A008284 partitions) {
    super(1, 1, n -> new Integer[] {1, n}, (n, k) -> partitions.a(n, k).multiply(k));
  }
}
