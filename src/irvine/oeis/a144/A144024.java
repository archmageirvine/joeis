package irvine.oeis.a144;

import irvine.oeis.a005.A005614;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A144024 Eigentriangle by rows, T(n,k) = A005614(n-k)*b(k-1), where b(0)=1 and b(j)=A144023(j) for j &gt;= 1.
 * @author Gregory Morse
 */
public class A144024 extends Eigentriangle {

  /** Construct the sequence. */
  public A144024() {
    super(1, new A005614(), Input.COLUMN);
  }
}
