package irvine.oeis.recur;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Greedy permutation with coprime consecutive moduli, inserting the least unused value as soon as possible.
 * @author Gregory Morse
 */
public abstract class CongruencePermutation extends AbstractSequence {

  private final MexSequence mSeq;

  /**
   * Start with the first allowed value.
   * @param offset first index and value
   */
  protected CongruencePermutation(final int offset) {
    super(offset);
    mSeq = new MexSequence(offset, (s, n) -> {
      final Z v = s.mex();
      final Z m = modulus(n);
      final Z r = residue(s.previous());
      if (v.subtract(r).mod(m).isZero()) {
        return v;
      }
      // Insert the least unused bridge satisfying both consecutive congruences.
      final Z q = modulus(n + 1);
      final Z step = m.multiply(q);
      Z k = r.add(m.multiply(bridge(v).subtract(r).multiply(m.modInverse(q)))).mod(step);
      while (s.contains(k)) {
        k = k.add(step);
      }
      return k;
    }, String.valueOf(offset));
  }

  protected Z modulus(final long n) {
    return Z.valueOf(n);
  }

  protected Z residue(final Z previous) {
    return previous;
  }

  protected Z bridge(final Z least) {
    return least;
  }

  @Override
  public Z next() {
    return mSeq.next();
  }
}
