package irvine.oeis.a199;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A199636 Irregular rows of odd numbers that produce n even numbers in their Collatz iteration.
 * @author Gregory Morse
 */
public class A199636 extends AbstractSequence {

  private List<Z> mLevel = Collections.singletonList(Z.ONE);
  private Iterator<Z> mRow = Collections.emptyIterator();

  /** Construct the sequence. */
  public A199636() {
    super(4);
  }

  private List<Z> nextRow() {
    final List<Z> next = new ArrayList<>();
    final List<Z> odds = new ArrayList<>();
    // Each additional halving gives the predecessor 2x, optionally preceded
    // by the odd (2x-1)/3. Exclude 1 to avoid revisiting the terminal cycle.
    for (final Z x : mLevel) {
      final Z y = x.multiply2();
      next.add(y);
      if (x.mod(3) == 2 && !Z.TWO.equals(x)) {
        odds.add(y.subtract(1).divide(3));
      }
    }
    next.addAll(odds);
    mLevel = next;
    Collections.sort(odds);
    return odds;
  }

  /**
   * Compute the odd starting values for a given number of halvings.
   * @param n number of halvings
   * @return the row in increasing order
   */
  public static List<Z> row(final int n) {
    final A199636 seq = new A199636();
    for (int k = 1; k < n; ++k) {
      seq.nextRow();
    }
    return n == 0 ? Collections.singletonList(Z.ONE) : seq.nextRow();
  }

  @Override
  public Z next() {
    while (!mRow.hasNext()) {
      mRow = nextRow().iterator();
    }
    return mRow.next();
  }
}
