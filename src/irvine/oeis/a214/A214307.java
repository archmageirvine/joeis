package irvine.oeis.a214;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.SortedColorBracelets;
import java.util.function.Function;

/**
 * A214307 a(n) is the number of representative three-color bracelets (necklaces with turn over allowed) with n beads for n &gt;= 3.
 * @author Gregory Morse
 */
public class A214307 extends LambdaSequence {

  private static Function<Long, Z> terms() {
    final SortedColorBracelets profiles = new SortedColorBracelets();
    return n -> profiles.exactly(Math.toIntExact(n), 3);
  }

  /** Construct the sequence. */
  public A214307() {
    super(3, terms());
  }
}
