package irvine.oeis.a167;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A167234 Smallest number such that no two divisors of n are congruent modulo a(n).
 * @author Gregory Morse
 */
public class A167234 extends LambdaSequence {

  /** Construct the sequence. */
  public A167234() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisors();
      final HashSet<Long> residues = new HashSet<>();
      for (long m = d.length; ; ++m) {
        residues.clear();
        for (final Z k : d) {
          if (!residues.add(k.mod(m))) {
            break;
          }
        }
        if (residues.size() == d.length) {
          return Z.valueOf(m);
        }
      }
    });
  }
}
