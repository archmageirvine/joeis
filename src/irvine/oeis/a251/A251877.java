package irvine.oeis.a251;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A251877 Number of (n+2)X(n+2) 0..4 arrays with every 3X3 subblock row and column sum prime and every diagonal and antidiagonal sum nonprime.
 * @author Gregory Morse
 */
public class A251877 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    // Each strip width is needed only once.
    return new A251885().matrixElement(++mN, mN);
  }
}
