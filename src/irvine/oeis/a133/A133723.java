package irvine.oeis.a133;

import irvine.math.z.Z;

import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.MinimalCoverCounts;
import java.util.function.Function;

/**
 * A133723 Column 4 of triangle in A133721.
 * @author Gregory Morse
 */
public class A133723 extends LambdaSequence {

  private static Function<Long, Z> column(final MinimalCoverCounts counts) {
    return n -> counts.count(Math.toIntExact(n), 4);
  }

  /** Construct the sequence. */
  public A133723() {
    super(1, column(new MinimalCoverCounts()));
  }
}
