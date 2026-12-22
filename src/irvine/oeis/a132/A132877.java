package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import java.util.function.Function;

/**
 * A132877 Column 0 of triangle A132875.
 * @author Gregory Morse
 */
public class A132877 extends LambdaSequence {

  private static Function<Long, Z> column(final A132875 triangle) {
    return n -> triangle.get(Math.toIntExact(n), 0);
  }

  /** Construct the sequence. */
  public A132877() {
    super(0, column(new A132875()));
  }
}
