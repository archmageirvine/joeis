package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A176344 T(n,k) = 1 + A176343(n) - A176343(k) - A176343(n-k), triangle read by rows (n &gt;= 0, 0 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A176344 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A176344() {
    super(new A176343(), Z::add, (a, b) -> a.subtract(b).add(1));
  }
}
