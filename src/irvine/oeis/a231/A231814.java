package irvine.oeis.a231;

import java.util.TreeMap;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a005.A005382;

/**
 * A231814 Squarefree numbers (from A005117) with prime divisors in a 2p-1 progression.
 * @author Gregory Morse
 */
public class A231814 extends Sequence1 {

  private final TreeMap<Z, Z> mChains = new TreeMap<>();
  private final Sequence mStarts;
  private final int mSign;
  private Z mP;

  protected A231814(final Sequence starts, final int sign) {
    mStarts = starts;
    mSign = sign;
    mP = starts.next();
  }

  /** Construct the sequence. */
  public A231814() {
    this(new A005382(), -1);
  }

  @Override
  public Z next() {
    final Z q = mP.multiply2().add(mSign);
    final Z pair = mP.multiply(q);
    if (mChains.isEmpty() || pair.compareTo(mChains.firstKey()) < 0) {
      mChains.put(pair, q);
      mP = mStarts.next();
    }
    final Z product = mChains.firstKey();
    final Z next = mChains.remove(product).multiply2().add(mSign);
    if (next.isProbablePrime()) {
      mChains.put(product.multiply(next), next);
    }
    return product;
  }
}
