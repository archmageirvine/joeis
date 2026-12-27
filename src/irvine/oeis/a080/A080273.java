package irvine.oeis.a080;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * A080273 Orbit size of each tree A080263(n) under Meeussen's bf&lt;-&gt;df map on binary trees.
 * @author Gregory Morse
 */
public class A080273 extends Sequence0 {

  private final Sequence mTrees;

  A080273(final Sequence trees) {
    mTrees = trees;
  }

  /** Construct the sequence. */
  public A080273() {
    this(new A080263());
  }

  private static int visit(final int[] left, final boolean[] output, final int k, final int pos) {
    output[pos] = left[k] != 0;
    if (left[k] == 0) {
      return pos + 1;
    }
    final int r = visit(left, output, left[k], pos + 1);
    return visit(left, output, left[k] + 1, r);
  }

  @Override
  public Z next() {
    final Z code = mTrees.next();
    final boolean[] start = new boolean[code.bitLength() + 1];
    for (int k = 0; k < code.bitLength(); ++k) {
      start[k] = code.testBit(code.bitLength() - 1 - k);
    }
    final int[] left = new int[start.length];
    boolean[] a = start.clone();
    boolean[] b = new boolean[a.length];
    long count = 0;
    do {
      // As in A057117, read breadth first and write depth first.
      // Reuse the storage across the orbit, which may have millions of terms.
      int child = 1;
      for (int k = 0; k < a.length; ++k) {
        left[k] = a[k] ? child : 0;
        if (a[k]) {
          child += 2;
        }
      }
      visit(left, b, 0, 0);
      final boolean[] t = a;
      a = b;
      b = t;
      ++count;
    } while (!Arrays.equals(a, start));
    return Z.valueOf(count);
  }
}
