package irvine.oeis.a328;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A328274 Numbers m such that phi(m) = rad(m)^3, where phi is the Euler totient function (A000010) and rad is the squarefree kernel function (A007947).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A328274 extends FiniteSequence {

  /** Construct the sequence. */
  public A328274() {
    super(1, FINITE, new int[0]);
    final TreeSet<Z> terms = new TreeSet<>();
    search(terms, Z.ONE, Z.ONE, Z.ONE);
    for (final Z n : terms) {
      add(n);
    }
  }

  // For a fixed radical r, m/r = r^3/phi(r). Each new prime p requires p-1
  // to divide the current quotient, as no later prime can supply its factors.
  // After p = 2 every step decreases the 2-adic valuation of the quotient.
  private void search(final TreeSet<Z> terms, final Z r, final Z quotient, final Z last) {
    terms.add(r.multiply(quotient));
    for (final Z d : Jaguar.factor(quotient).divisorsSorted()) {
      final Z p = d.add(1);
      if (p.compareTo(last) > 0 && p.isPrime()) {
        search(terms, r.multiply(p), quotient.divide(d).multiply(p.pow(3)), p);
      }
    }
  }
}
