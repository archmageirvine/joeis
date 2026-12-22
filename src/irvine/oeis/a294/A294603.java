package irvine.oeis.a294;

import irvine.math.z.Z;
import irvine.oeis.BlockInsertionWords;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000670;
import java.util.function.Function;

/**
 * A294603 Number of words of semilength n over n-ary alphabet, either empty or beginning with the first letter of the alphabet, such that the index set of occurring letters is an integer interval [1, k], that can be built by repeatedly inserting doublets into the initially empty word.
 * @author Gregory Morse
 */
public class A294603 extends LambdaSequence {

  private static Function<Long, Z> rowSums() {
    final DirectSequence orderedBell = new CachedSequence(0, new A000670()::a);
    return n -> BlockInsertionWords.weighted(n, 2, orderedBell::a);
  }

  /** Construct the sequence. */
  public A294603() {
    super(0, rowSums());
  }
}
