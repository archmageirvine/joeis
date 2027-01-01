package irvine.oeis.a156;

import irvine.math.z.Z;
import irvine.oeis.a078.A078012;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A156072 T(n,k) = 1 + a(n) - a(k) - a(n - k), where a(n) = A078012(n+2), triangle read by rows (n &gt;= 0, 0 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A156072 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A156072() {
    super(new A078012().skip(2), Z::add, (a, b) -> a.subtract(b).add(1));
  }
}
