package irvine.oeis.a096;

import irvine.math.z.Z;

/**
 * A096610 a(n)=number of Catalan knight paths in right half-plane from (0,0) to (n,1).
 * @author Gregory Morse
 */
public class A096610 extends A096608 {

  @Override
  public Z next() {
    return nextColumn(1);
  }
}
