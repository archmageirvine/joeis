package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.Collections;
import java.util.Iterator;

/**
 * A292685 Irregular table where row n lists the positive integers k not divisible by 10 such that f(kN) = f(N) for N = A292683(n) and f(x) = x / (x without its first digit: A217657(x)).
 * @author Gregory Morse
 */
public class A292685 extends Sequence1 {

  private final A292683 mSource = new A292683();
  private Iterator<Z> mRow = Collections.emptyIterator();

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      mRow = A292683.multipliers(mSource.next()).iterator();
    }
    return mRow.next();
  }

  /** Construct the sequence. */
  public A292685() {
    super();
  }
}
