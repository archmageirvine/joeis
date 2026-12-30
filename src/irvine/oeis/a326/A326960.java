package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.a059.A059052;

/**
 * A326960 Number of sets of subsets of {1..n} covering all n vertices whose dual is a (strict) antichain, also called covering T_1 sets of subsets.
 * @author Gregory Morse
 */
public class A326960 extends A059052 {

  private int mN = -1;

  @Override
  public Z next() {
    // For n > 1 separation implies coverage. At n = 1 require the singleton edge.
    final Z t = super.next();
    return ++mN == 1 ? t.divide2() : t;
  }
}
