package irvine.oeis.a076;

import irvine.math.z.Z;

/**
 * A076951 Smallest k &gt; 0 such that nk-1 is an n-th power, or 0 if no such number exists.
 * @author Gregory Morse
 */
public class A076951 extends A076952 {

  private long mN = 0;

  @Override
  public Z next() {
    return super.next().add(1).divide(++mN);
  }
}
