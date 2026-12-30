package irvine.oeis.a273;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.a002.A002808;

/**
 * A273227 Consider all ways of writing the n-th composite number as the product of two divisors d1*d2 = d3*d4 = ...; a(n) is the minimum of the sums {d1 + d2, d3 + d4, ...}.
 * @author Gregory Morse
 */
public class A273227 extends A002808 {

  @Override
  public Z next() {
    final Z[] d = Jaguar.factor(super.next()).divisorsSorted();
    return d[d.length / 2].add(d[(d.length - 1) / 2]);
  }
}
