package irvine.oeis.a112;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a057.A057005;
import irvine.oeis.a057.A057006;

/**
 * A112613 Related to enumeration of branched orientable surface coverings over a non-orientable surface.
 * @author Georg Fischer
 */
public class A112613 extends Sequence1 {

  private final Sequence mBase;
  private final Sequence mDouble;
  private final Deque<Z> mPairs = new ArrayDeque<>();
  private int mN = 0;

  protected A112613(final Sequence base, final Sequence doubleCover) {
    mBase = base;
    mDouble = doubleCover;
  }

  /** Construct the sequence. */
  public A112613() {
    this(new A057005(), new A057006());
  }

  @Override
  public Z next() {
    // Goulden, Kwak and Lee, Table 2. Interchanging the two colors acts on
    // connected covers of the balanced double cover. In a fixed multiset
    // a nonfixed pair must occur together, contributing at twice its size.
    final Z total = mDouble.next();
    final Z fixed = (++mN & 1) == 0 ? mBase.next().subtract(mPairs.removeFirst()) : mBase.next();
    final Z pairs = total.subtract(fixed).divide2();
    mPairs.addLast(pairs);
    return total.subtract(pairs);
  }
}
