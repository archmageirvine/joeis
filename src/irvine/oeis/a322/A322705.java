package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A322705 Number of k-uniform k-regular hypergraphs spanning n vertices, for some 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A322705 extends RowSumSequence {

  private boolean mFirst = true;

  /** Construct the sequence. */
  public A322705() {
    super(0, new A322706());
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ONE;
    }
    return super.next();
  }
}
