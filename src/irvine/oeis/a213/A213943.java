package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.SortedColorBracelets;
import java.util.function.Function;

/**
 * A213943 Row sums of partition array A213939 and triangle A213940: number of representative bracelets with n beads and up to n colors.
 * @author Gregory Morse
 */
public class A213943 extends LambdaSequence {

  private static Function<Long, Z> terms() {
    final SortedColorBracelets profiles = new SortedColorBracelets();
    return n -> profiles.total(Math.toIntExact(n));
  }

  /** Construct the sequence. */
  public A213943() {
    super(1, terms());
  }
}
