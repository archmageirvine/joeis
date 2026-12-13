package irvine.oeis.a285;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.prime.Puma;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a065.A065642;

/**
 * A285333 a(n) = A048675(A285332(n)).
 * @author Gregory Morse
 */
public class A285333 extends Sequence0 {

  private static final class Node {
    private final Z mValue;
    private final Z[] mPrimes;
    private final int[] mIndices;

    private Node(final Z value, final Z[] primes, final int[] indices) {
      mValue = value;
      mPrimes = primes;
      mIndices = indices;
    }
  }

  private final Map<Z, Node> mNodes = new HashMap<>();
  private Z mN = Z.NEG_ONE;

  /** Construct the sequence. */
  public A285333() {
    mNodes.put(Z.ZERO, new Node(Z.ONE, new Z[0], new int[0]));
    mNodes.put(Z.ONE, new Node(Z.TWO, new Z[] {Z.TWO}, new int[] {0}));
  }

  private Node node(final Z n) {
    final Node known = mNodes.get(n);
    if (known != null) {
      return known;
    }
    // Preserve the prime support already known from the A285332 recursion.
    final Node parent = node(n.divide2());
    final Node result;
    if (n.isEven()) {
      final Z mask = parent.mValue;
      final Z[] primes = new Z[mask.bitCount()];
      final int[] indices = new int[primes.length];
      Z value = Z.ONE;
      int k = 0;
      for (int j = 0; j < mask.bitLength(); ++j) {
        if (mask.testBit(j)) {
          final Z p = Puma.primeZ(j + 1L);
          primes[k] = p;
          indices[k++] = j;
          value = value.multiply(p);
        }
      }
      result = new Node(value, primes, indices);
    } else {
      result = new Node(A065642.successor(parent.mValue, parent.mPrimes), parent.mPrimes, parent.mIndices);
    }
    mNodes.put(n, result);
    return result;
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    if (mN.isEven()) {
      return mN.isZero() ? Z.ZERO : node(mN.divide2()).mValue;
    }
    final Node term = node(mN);
    Z n = term.mValue;
    Z sum = Z.ZERO;
    for (int k = 0; k < term.mPrimes.length; ++k) {
      final Z p = term.mPrimes[k];
      int e = 0;
      do {
        n = n.divide(p);
        ++e;
      } while (n.mod(p).isZero());
      sum = sum.add(Z.valueOf(e).shiftLeft(term.mIndices[k]));
    }
    return sum;
  }
}
