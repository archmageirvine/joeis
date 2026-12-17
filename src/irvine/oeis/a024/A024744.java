package irvine.oeis.a024;

import irvine.math.z.Z;

/**
 * A024744 a(n) = s(n+3)/6, where s is A024743.
 * @author Sean A. Irvine
 */
public class A024744 extends A024743 {

  @Override
  public Z a(final long n) {
    return super.a(n + 3).divide(6);
  }
}
