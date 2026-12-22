package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.SortedColorBracelets;
import java.util.function.Function;

/**
 * A213942 a(n) is the number of representative two-color bracelets (necklaces with turnover allowed) with n beads for n &gt;= 2.
 * @author Gregory Morse
 */
public class A213942 extends LambdaSequence {

  private static Function<Long, Z> terms() {
    final SortedColorBracelets profiles = new SortedColorBracelets();
    return n -> profiles.exactly(Math.toIntExact(n), 2);
  }

  /** Construct the sequence. */
  public A213942() {
    super(2, terms());
  }
}
