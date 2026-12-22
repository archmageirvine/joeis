package irvine.oeis.a214;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.SortedColorBracelets;
import java.util.function.Function;

/**
 * A214309 a(n) is the number of representative four-color bracelets (necklaces with turning over allowed) with n beads, for n &gt;= 4.
 * @author Gregory Morse
 */
public class A214309 extends LambdaSequence {

  private static Function<Long, Z> terms() {
    final SortedColorBracelets profiles = new SortedColorBracelets();
    return n -> profiles.exactly(Math.toIntExact(n), 4);
  }

  /** Construct the sequence. */
  public A214309() {
    super(4, terms());
  }
}
