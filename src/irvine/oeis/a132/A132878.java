package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import java.util.function.Function;

/**
 * A132878 Column 1 of triangle A132875.
 * @author Gregory Morse
 */
public class A132878 extends LambdaSequence {

  private static Function<Long, Z> column(final A132875 triangle) {
    return n -> triangle.get(Math.toIntExact(n + 1), 1);
  }

  /** Construct the sequence. */
  public A132878() {
    super(0, column(new A132875()));
  }
}
