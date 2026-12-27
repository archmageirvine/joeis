package irvine.oeis.a195;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A195814 Numbers k which use half of the ten digits such that they have at least one factorization k=p*q that uses remaining half of the digits that are not in k.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A195814 extends FiniteSequence {

  /** Construct the sequence. */
  public A195814() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> values = new TreeSet<>();
    for (int p = 2; p < 100; ++p) {
      final int limit = p < 10 ? 10000 : 1000;
      for (int q = limit / 10; q < limit; ++q) {
        final int k = p * q;
        if (k >= 10000 && (Functions.SYNDROME.i(p) | Functions.SYNDROME.i(q) | Functions.SYNDROME.i(k)) == 1023) {
          values.add(Z.valueOf(k));
        }
      }
    }
    values.forEach(this::add);
  }
}
