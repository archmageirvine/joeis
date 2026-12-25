package irvine.oeis.a133;

import irvine.math.z.Z;

import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.MinimalCoverCounts;
import java.util.function.Function;

/**
 * A133720 Column 5 of array in A133713.
 * @author Gregory Morse
 */
public class A133720 extends LambdaSequence {

  private static Function<Long, Z> column(final MinimalCoverCounts counts) {
    return n -> counts.coefficient(Math.toIntExact(n), 5);
  }

  /** Construct the sequence. */
  public A133720() {
    super(2, column(new MinimalCoverCounts()));
  }
}
