package irvine.oeis.a220;

import irvine.math.z.Z;
import irvine.oeis.a211.A211345;

/**
 * A220480 The number of n-digit numbers where last k digits are divisible by the k-th prime for k = 1..n.
 * @author Georg Fischer
 */
public class A220480 extends A211345 {

  /** Construct the sequence. */
  public A220480() {
    super(row -> Z.valueOf(row.size()));
  }
}
