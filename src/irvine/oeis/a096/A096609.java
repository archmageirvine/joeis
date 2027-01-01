package irvine.oeis.a096;

import irvine.math.z.Z;

/**
 * A096609 a(n)=number of Catalan knight paths in right half-plane from (0,0) to (n,0).
 * @author Gregory Morse
 */
public class A096609 extends A096608 {

  @Override
  public Z next() {
    return nextColumn(0);
  }
}
