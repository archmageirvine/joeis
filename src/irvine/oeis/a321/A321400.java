package irvine.oeis.a321;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000111;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A321400 A family of sequences converging to the exponential limit of sec + tan (A320956). Square array A(n, k) for n &gt;= 0 and k &gt;= 0, read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A321400 extends LambdaTriangle {

  private A321400(final DirectSequence zigzag) {
    // The mean k-th power of the number of fixed points in S_n counts partitions into at most n blocks.
    super(0, (n, k) -> {
      Z sum = Z.ZERO;
      for (int j = 0; j <= Math.min(k, n - k); ++j) {
        sum = sum.add(Functions.STIRLING2.z(n - k, j));
      }
      return sum.multiply(zigzag.a(n - k));
    });
  }

  /** Construct the sequence. */
  public A321400() {
    this(DirectSequence.create(new A000111()));
  }
}
