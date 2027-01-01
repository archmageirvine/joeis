package irvine.oeis.a245;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A245907 Let D = {d(n,i)}, i = 1..q, denote the set of divisors of n; then a(n) = number of multiplicative groups G(n,p) = D/kZ, 1 &lt; k &lt; n.
 * @author Gregory Morse
 */
public class A245907 extends LambdaSequence {

  /** Construct the sequence. */
  public A245907() {
    super(2, n -> {
      final Z[] d = Jaguar.factor(n).divisors();
      final Set<Long> residues = new HashSet<>();
      long count = 0;
      for (long k = 2; k < n; ++k) {
        if (Functions.GCD.l(n, k) == 1) {
          residues.clear();
          for (final Z v : d) {
            residues.add(v.mod(k));
          }
          // A finite nonempty subset of the units is a subgroup iff closed.
          boolean closed = true;
          for (final long x : residues) {
            for (final long y : residues) {
              if (!residues.contains(LongUtils.modMultiply(x, y, k))) {
                closed = false;
                break;
              }
            }
            if (!closed) {
              break;
            }
          }
          if (closed) {
            ++count;
          }
        }
      }
      return Z.valueOf(count);
    });
  }
}
