package irvine.oeis.a280;
// manually divmul at 2021-08-20 23:36

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a007.A007302;

/**
 * A280737 a(n) = A007302(n) - 1.
 * @author Georg Fischer
 */
public class A280737 extends Sequence1 {

  private final A007302 mSource = new A007302();

  /** Construct the sequence. */
  public A280737() {
    mSource.next();
  }

  @Override
  public Z next() {
    return mSource.next().subtract(1);
  }
}
