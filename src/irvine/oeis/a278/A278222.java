package irvine.oeis.a278;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.DirectSequence;

/**
 * A278222 The least number with the same prime signature as A005940(n+1).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A278222 extends AbstractSequence implements DirectSequence {

  private long mN = -1;

  /** Construct the sequence. */
  public A278222() {
    super(0);
  }

  @Override
  public Z a(final Z n) {
    // The nonzero prime exponents of a Doudna label are the lengths
    // of the maximal runs of ones in its binary rank.
    final List<Integer> exponents = new ArrayList<>();
    Z word = n;
    while (!word.isZero()) {
      word = word.shiftRight(word.getLowestSetBit());
      final int length = word.add(1).getLowestSetBit();
      exponents.add(length);
      word = word.shiftRight(length);
    }
    exponents.sort(Comparator.reverseOrder());
    Z product = Z.ONE;
    for (int j = 0; j < exponents.size(); ++j) {
      product = product.multiply(Functions.PRIME.z(j + 1).pow(exponents.get(j)));
    }
    return product;
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
