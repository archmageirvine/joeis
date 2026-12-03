package irvine.oeis.a225;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A225547 Fixed points of A225546.
 * @author Gregory Morse
 */
public class A225547 extends Sequence1 {

  private static final class Product implements Comparable<Product> {
    private final Z mValue;
    private final int mLargest;

    private Product(final Z value, final int largest) {
      mValue = value;
      mLargest = largest;
    }

    @Override
    public int compareTo(final Product other) {
      return mValue.compareTo(other.mValue);
    }
  }

  private final Fast mPrime = new Fast();
  private final List<Z> mPrimes = new ArrayList<>();
  private final List<Z> mAtoms = new ArrayList<>();
  private final PriorityQueue<Z> mPendingAtoms = new PriorityQueue<>();
  private final PriorityQueue<Product> mProducts = new PriorityQueue<>();
  private Z mNextPrime = Z.TWO;
  private Z mNextWeight = Z.ONE;
  private Z mNextBound = Z.TWO;

  /** Construct the sequence. */
  public A225547() {
    mProducts.add(new Product(Z.ONE, -1));
  }

  // A fixed point has a symmetric matrix of exponent bits. A selectable
  // atom is a diagonal bit or a pair of transposed off-diagonal bits.
  private void addAtoms() {
    Z weight = Z.ONE;
    for (final Z p : mPrimes) {
      mPendingAtoms.add(p.pow(mNextWeight).multiply(mNextPrime.pow(weight)));
      weight = weight.multiply2();
    }
    mPendingAtoms.add(mNextPrime.pow(mNextWeight));
    mPrimes.add(mNextPrime);
    mNextPrime = mPrime.nextPrime(mNextPrime);
    mNextWeight = weight.multiply2();
    // Every atom in a future row contains a prime to at least this power.
    mNextBound = Z.TWO.pow(mNextWeight);
  }

  private Z atom(final int index) {
    while (mAtoms.size() <= index) {
      while (mPendingAtoms.isEmpty() || mPendingAtoms.peek().compareTo(mNextBound) >= 0) {
        addAtoms();
      }
      mAtoms.add(mPendingAtoms.remove());
    }
    return mAtoms.get(index);
  }

  @Override
  public Z next() {
    final Product product = mProducts.remove();
    final int next = product.mLargest + 1;
    final Z a = atom(next);
    // Append the next atom or replace the largest atom with it. These
    // are disjoint ways to create a subset, with parents smaller than children.
    mProducts.add(new Product(product.mValue.multiply(a), next));
    if (product.mLargest >= 0) {
      mProducts.add(new Product(product.mValue.divide(atom(product.mLargest)).multiply(a), next));
    }
    return product.mValue;
  }
}
