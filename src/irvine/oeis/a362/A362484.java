package irvine.oeis.a362;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A362484 Irregular table read by rows in which the n-th row consists of all the numbers m such that iphi(m) = n, where iphi is the infinitary totient function A091732.
 * @author Gregory Morse
 */
public class A362484 extends Sequence1 {

  private Z mN = Z.ZERO;
  private Iterator<Z> mRow = Collections.emptyIterator();

  private static void search(final List<Z> factors, final int from, final Z left, final Z product, final List<Z> row) {
    if (left.isOne()) {
      // The factor 2 can be used or omitted because it contributes 2 - 1.
      row.add(product);
      row.add(product.multiply2());
    } else {
      for (int k = from; k < factors.size(); ++k) {
        final Z d = factors.get(k);
        if (d.compareTo(left) > 0) {
          break;
        }
        final Z[] division = left.divideAndRemainder(d);
        if (division[1].isZero()) {
          search(factors, k + 1, division[0], product.multiply(d.add(1)), row);
        }
      }
    }
  }

  static List<Z> preimages(final Z n) {
    final List<Z> factors = new ArrayList<>();
    for (final Z d : Jaguar.factor(n).divisorsSorted()) {
      if (!d.isOne()) {
        final FactorSequence fs = Jaguar.factor(d.add(1));
        final Z[] primes = fs.toZArray();
        if (primes.length == 1 && Integer.bitCount(fs.getExponent(primes[0])) == 1) {
          factors.add(d);
        }
      }
    }
    // Each distinct Fermi-Dirac prime q contributes q - 1; hence
    // every q > 2 used in a preimage appears among these factors.
    final List<Z> row = new ArrayList<>();
    search(factors, 0, n, Z.ONE, row);
    Collections.sort(row);
    return row;
  }

  @Override
  public Z next() {
    while (!mRow.hasNext()) {
      mN = mN.add(1);
      mRow = preimages(mN).iterator();
    }
    return mRow.next();
  }
}
