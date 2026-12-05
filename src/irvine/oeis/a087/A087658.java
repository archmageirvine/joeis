package irvine.oeis.a087;

import irvine.math.z.Z;

/**
 * A087658 Repeated terms in A087657 (a(n) = |prime(n)-a(n-1)| + |prime(n)-a(n-2)| + |prime(n)-a(n-3)| ).
 * @author Sean A. Irvine
 */
public class A087658 extends A087657 {

  private Z mA = super.next();

  @Override
  public Z next() {
    while (true) {
      final Z t = mA;
      mA = super.next();
      if (t.equals(mA)) {
        return t;
      }
    }
  }
}

