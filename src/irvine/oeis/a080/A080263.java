package irvine.oeis.a080;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A080263 A014486-encoding of the branch-reduced binomial-mod-2 binary trees.
 * @author Gregory Morse
 */
public class A080263 extends Sequence0 {

  private final boolean mExtend;
  private final boolean mBreadthFirst;
  private int mN;

  A080263(final boolean extend, final boolean breadthFirst) {
    mExtend = extend;
    mN = extend ? -2 : -1;
    mBreadthFirst = breadthFirst;
  }

  /** Construct the sequence. */
  public A080263() {
    this(false, false);
  }

  private StringBuilder row(final List<StringBuilder> rows, final int r) {
    final int level = mBreadthFirst ? r : 0;
    if (level == rows.size()) {
      rows.add(new StringBuilder());
    }
    return rows.get(level);
  }

  private void visit(final List<StringBuilder> rows, final int r, final int k) {
    // A live cell has a unique live parent. By Lucas, it is live iff k is a submask of r.
    if (r <= mN && (r & k) == k) {
      row(rows, r).append('1');
      visit(rows, r + 1, k);
      visit(rows, r + 1, k + 1);
    } else if (mExtend) {
      row(rows, r).append('1');
      row(rows, r + 1).append("00");
    } else {
      row(rows, r).append('0');
    }
  }

  @Override
  public Z next() {
    final List<StringBuilder> rows = new ArrayList<>();
    ++mN;
    visit(rows, 0, 0);
    return new Z(String.join("", rows), 2).divide2();
  }
}
