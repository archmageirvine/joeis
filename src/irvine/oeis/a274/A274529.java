package irvine.oeis.a274;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a269.A269526;

/**
 * A274529 Total number of distinct numbers in the first n antidiagonals of infinite Sudoku-type array A269526.
 * @author Gregory Morse
 */
public class A274529 extends AbstractSequence {

  /** Construct the sequence. */
  public A274529() {
    super(1);
  }

  private final Sequence mA = new A269526();
  private final Set<Z> mSeen = new HashSet<>();
  private int mN = 0;
  @Override
  public Z next() {
    for (int k = ++mN; k > 0; --k) {
      mSeen.add(mA.next());
    }
    return Z.valueOf(mSeen.size());
  }
}
