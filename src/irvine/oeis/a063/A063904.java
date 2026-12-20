package irvine.oeis.a063;

import irvine.math.z.Z;

/**
 * A063904 a(1) = 2, a(2) = 3 and a(k+1) is the least prime not already chosen that divides some a(i)*a(j)+1, where 1&lt;=i&lt;j&lt;=k.
 * @author Sean A. Irvine
 */
public class A063904 extends A063884 {

  /** Construct the sequence. */
  public A063904() {
    super(1);
  }

  @Override
  public Z next() {
    final Z t = mA.pollFirst();
    for (final Z v : mUsed) {
      update(v.multiply(t).add(1));
    }
    mUsed.add(t);
    return t;
  }
}
