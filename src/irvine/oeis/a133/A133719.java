package irvine.oeis.a133;

import irvine.math.z.Z;

import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.MinimalCoverCounts;
import java.util.function.Function;

/**
 * A133719 Column 4 of array in A133713.
 * @author Gregory Morse
 */
public class A133719 extends LambdaSequence {

  private static Function<Long, Z> column(final MinimalCoverCounts counts) {
    return n -> counts.coefficient(Math.toIntExact(n), 4);
  }

  /** Construct the sequence. */
  public A133719() {
    super(2, column(new MinimalCoverCounts()));
  }
}
