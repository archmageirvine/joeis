package irvine.oeis.a003;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A003006 Number of n-level ladder expressions with A001622.
 * @author Gregory Morse
 */
public class A003006 extends Sequence1 {

  private int mN = 0;
  private Z mMask;

  // Write an expression as phi^(phi^e). Combining expressions with
  // exponents e and f gives e + phi^f. Use the formal reduction in
  // Reshetnikov's program: collect integer powers in Z[phi], treating
  // the other powers as distinct formal summands.
  private void collect(final Map<List<Z>, Z> sums, final int size, final Z a, final Z b, final int k, final Z u, final Z v) {
    sums.merge(List.of(a, b), Z.ONE.shiftLeft(size), Z::or);
    Z x = u;
    Z y = v;
    for (int j = k; size + j < mN; ++j) {
      collect(sums, size + j, a.add(x), b.add(y), j, x, y);
      final Z t = x.add(y);
      x = y;
      y = t;
    }
  }

  // Bit i means this exponent can be made with i+1 copies of phi.
  private Z combine(final Z a, final Z b) {
    Z res = Z.ZERO;
    Z bits = a;
    while (!bits.isZero()) {
      final int k = bits.getLowestSetBit();
      res = res.or(b.shiftLeft(k));
      bits = bits.clearBit(k);
    }
    return res.and(mMask);
  }

  private Map<Z, Z> expand(final Map<Z, Z> base, final Map<Z, Z> counts) {
    Map<Z, Z> res = base;
    for (final Map.Entry<Z, Z> e : counts.entrySet()) {
      final Z atom = e.getKey().multiply2().and(mMask);
      if (!atom.isZero()) {
        final Map<Z, Z> next = new HashMap<>(res);
        Z ways = Z.ONE;
        int k = 0;
        for (Z sizes = atom; !sizes.isZero(); sizes = combine(sizes, atom)) {
          // Multisets of k summands chosen from this size class.
          ways = ways.multiply(e.getValue().add(k)).divide(++k);
          for (final Map.Entry<Z, Z> f : res.entrySet()) {
            if (sizes.getLowestSetBit() + f.getKey().getLowestSetBit() < mN) {
              next.merge(combine(sizes, f.getKey()), ways.multiply(f.getValue()), Z::add);
            }
          }
        }
        res = next;
      }
    }
    return res;
  }

  @Override
  public Z next() {
    mMask = Z.ONE.shiftLeft(++mN).subtract(1);
    final Map<List<Z>, Z> sums = new HashMap<>();
    collect(sums, 0, Z.ZERO, Z.ZERO, 1, Z.ONE, Z.ZERO);
    final Map<Z, Z> base = new HashMap<>();
    for (final Z sizes : sums.values()) {
      base.merge(sizes, Z.ONE, Z::add);
    }
    Map<Z, Z> counts = new HashMap<>(base);
    while (true) {
      final Map<Z, Z> atoms = new HashMap<>(counts);
      // The integer exponents 0, ..., n-1 are already handled by collect.
      for (int k = 0; k < mN; ++k) {
        atoms.compute(Z.ONE.shiftLeft(k), (s, v) -> Z.ONE.equals(v) ? null : v.subtract(1));
      }
      final Map<Z, Z> next = expand(base, atoms);
      if (counts.equals(next)) {
        return counts.entrySet().stream().filter(e -> e.getKey().testBit(mN - 1)).map(Map.Entry::getValue).reduce(Z.ZERO, Z::add);
      }
      counts = next;
    }
  }
}
