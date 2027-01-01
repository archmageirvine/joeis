package irvine.oeis.a096;

import irvine.math.z.Z;

/**
 * A096611 a(n)=number of Catalan knight paths in right half-plane from (0,0) to (n,2).
 * @author Gregory Morse
 */
public class A096611 extends A096608 {

  @Override
  public Z next() {
    return nextColumn(2);
  }
}
