package irvine.oeis.a098;

import irvine.math.z.Z;

/**
 * A098542 Triangle T, read by rows, such that the matrix square shifts T left one column and up one row, with T(0,0)=T(1,0)=1 and T(n,0)=0 for n&gt;1 and T(n,n)=1 for n&gt;=0.
 * @author Gregory Morse
 */
public class A098542 extends A098539 {

  @Override
  protected Z first(final int n, final Z second) {
    return n == 1 ? Z.ONE : Z.ZERO;
  }
}
