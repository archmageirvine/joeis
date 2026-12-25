package irvine.oeis.a133;

import irvine.math.z.Z;

import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.MinimalCoverCounts;
import java.util.function.Function;

/**
 * A133717 Row l=7 of array in A133713.
 * @author Gregory Morse
 */
public class A133717 extends LambdaSequence {

  private static Function<Long, Z> row(final MinimalCoverCounts counts) {
    return n -> counts.coefficient(7, Math.toIntExact(n));
  }

  /** Construct the sequence. */
  public A133717() {
    super(0, row(new MinimalCoverCounts()));
  }
}
