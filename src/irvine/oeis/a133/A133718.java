package irvine.oeis.a133;

import irvine.math.z.Z;

import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.MinimalCoverCounts;
import java.util.function.Function;

/**
 * A133718 Column 3 of array in A133713.
 * @author Gregory Morse
 */
public class A133718 extends LambdaSequence {

  private static Function<Long, Z> column(final MinimalCoverCounts counts) {
    return n -> counts.coefficient(Math.toIntExact(n), 3);
  }

  /** Construct the sequence. */
  public A133718() {
    super(2, column(new MinimalCoverCounts()));
  }
}
