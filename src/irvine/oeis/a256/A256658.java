package irvine.oeis.a256;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a255.A255973;

/**
 * A256658 Rectangular array by antidiagonals:  row n consists of numbers k such that F(n+1) is the trace of the minimal alternating Fibonacci representation of k, where F = A000045 (Fibonacci numbers).
 * @author Gregory Morse
 */
public class A256658 extends Sequence1 {

  private final int mSign;
  private final List<Sequence> mRows = new ArrayList<>();
  private int mRow = 0;

  /**
   * Construct the array.
   * @param sign sign of Fibonacci trace, or zero to group by length
   */
  protected A256658(final int sign) {
    mSign = sign;
  }

  /** Construct the sequence. */
  public A256658() {
    this(1);
  }

  @Override
  public Z next() {
    if (mRow == mRows.size()) {
      mRow = 0;
      final int n = mRows.size() + 1;
      final Z target = mSign == 0 ? Z.valueOf(n) : Functions.FIBONACCI.z(n + 1).multiply(mSign);
      final Sequence seq = mSign == 0 ? new A256660() : new A255973();
      mRows.add(new FilterPositionSequence(1, 1, seq.skip(1), target::equals));
    }
    return mRows.get(mRow++).next();
  }
}
