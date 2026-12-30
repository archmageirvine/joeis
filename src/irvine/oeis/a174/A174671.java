package irvine.oeis.a174;

import java.util.TreeMap;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.group.Monster;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A174671 Divisors of the order of the Monster group, sorted into decreasing order.
 * @author Gregory Morse
 */
public class A174671 extends Sequence1 {

  private final TreeMap<Z, Integer> mProducts = new TreeMap<>();
  private final Z[] mDivisors;

  /** Construct the sequence. */
  public A174671() {
    // Split off the 2, 3 and 5 parts and merge the sorted rows of products.
    final FactorSequence fs = Jaguar.factor(Monster.ORDER);
    Z smooth = Z.ONE;
    for (final Z p : fs.toZArray()) {
      if (p.compareTo(Z.FIVE) <= 0) {
        smooth = smooth.multiply(p.pow(fs.getExponent(p)));
      }
    }
    mDivisors = Jaguar.factor(Monster.ORDER.divide(smooth)).divisorsSorted();
    final int last = mDivisors.length - 1;
    for (final Z d : Jaguar.factor(smooth).divisors()) {
      mProducts.put(d.multiply(mDivisors[last]), last);
    }
  }

  @Override
  public Z next() {
    if (mProducts.isEmpty()) {
      return null;
    }
    final Z res = mProducts.lastKey();
    final int k = mProducts.remove(res);
    if (k > 0) {
      mProducts.put(res.divide(mDivisors[k]).multiply(mDivisors[k - 1]), k - 1);
    }
    return res;
  }
}
