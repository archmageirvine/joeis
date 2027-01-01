package irvine.oeis.a096;

import irvine.math.z.Z;

/**
 * A096612 a(n)=number of Catalan knight paths in right half-plane from (0,0) to (n,n).
 * @author Gregory Morse
 */
public class A096612 extends A096608 {

  private int mN;

  @Override
  public Z next() {
    return nextColumn(mN++);
  }
}
