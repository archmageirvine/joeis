package irvine.oeis.a133;

import irvine.math.z.Z;

import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.MinimalCoverCounts;
import java.util.function.Function;

/**
 * A133716 Row l=6 of array in A133713.
 * @author Gregory Morse
 */
public class A133716 extends LambdaSequence {

  private static Function<Long, Z> row(final MinimalCoverCounts counts) {
    return n -> counts.coefficient(6, Math.toIntExact(n));
  }

  /** Construct the sequence. */
  public A133716() {
    super(0, row(new MinimalCoverCounts()));
  }
}
