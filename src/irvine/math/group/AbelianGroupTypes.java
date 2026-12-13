package irvine.math.group;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

/**
 * Invariant factor lists of finite abelian groups of a given order.
 * @author Gregory Morse
 */
public final class AbelianGroupTypes {

  private AbelianGroupTypes() {
  }

  /**
   * Enumerate all isomorphism types of the specified order.
   * @param n positive group order
   * @return lists of nontrivial invariant factors, with largest factors last
   */
  public static List<List<Z>> types(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    List<List<Z>> result = List.of(List.of());
    for (final Z p : fs.toZArray()) {
      final List<List<Z>> next = new ArrayList<>();
      final IntegerPartition partitions = new IntegerPartition(fs.getExponent(p));
      int[] t;
      while ((t = partitions.next()) != null) {
        final List<Z> powers = new ArrayList<>();
        for (final int e : t) {
          powers.add(p.pow(e));
        }
        for (final List<Z> f : result) {
          final int len = Math.max(f.size(), powers.size());
          final List<Z> product = new ArrayList<>(len);
          for (int k = 0; k < len; ++k) {
            final Z a = k < f.size() ? f.get(f.size() - 1 - k) : Z.ONE;
            final Z b = k < powers.size() ? powers.get(k) : Z.ONE;
            product.add(a.multiply(b));
          }
          Collections.reverse(product);
          next.add(product);
        }
      }
      result = next;
    }
    return result;
  }
}
