package irvine.oeis.a252;

import irvine.math.z.Z;
import irvine.oeis.LuckySieve;
import irvine.oeis.Sequence1;
import irvine.oeis.a055.A055396;
import irvine.oeis.a078.A078898;

/**
 * A252460 Inverse permutation to A083221 considered as a permutation of natural numbers (with assumption that a(1) = 1).
 * @author Gregory Morse
 */
public class A252460 extends Sequence1 {

  private final A055396 mRows = new A055396();
  private final A078898 mColumns = new A078898();

  /** Construct the sequence. */
  public A252460() {
    mColumns.next(); // The column sequence starts at n=0.
  }

  @Override
  public Z next() {
    final Z row = mRows.next();
    final Z column = mColumns.next();
    return row.isZero() ? Z.ONE : LuckySieve.index(2, row, column);
  }
}
