package irvine.oeis.a326;

import java.util.HashSet;
import java.util.Set;

import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A326777 Lexicographically earliest sequence of distinct positive integers such that for any n &gt; 0, the area of the triangle ((n, a(n)), (n+1, a(n+1)), (n+2, a(n+2))) is unique.
 * @author Gregory Morse
 */
public class A326777 extends GreedyAdjacentSequence {

  private final Set<Long> mAreas = new HashSet<>();

  /** Construct the sequence. */
  public A326777() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return mAreas.add(Math.abs((long) older - 2L * last + k));
  }
}
