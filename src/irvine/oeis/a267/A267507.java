package irvine.oeis.a267;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A267507 Prime numbers n such that n-1 is squarefree and all prime divisors of n-1 other than 19 are in the sequence.
 * @author Georg Fischer, Gregory Morse
 */
public class A267507 extends FiniteSequence {

  /** Construct the sequence. */
  public A267507() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> products = new TreeSet<>();
    products.add(Z.ONE);
    products.add(Z.valueOf(19));
    final List<Z> smaller = new ArrayList<>();
    while (!products.isEmpty()) {
      final Z d = products.pollFirst();
      smaller.add(d);
      final Z p = d.add(1);
      if (p.isPrime()) {
        add(p);
        // Multiply p by every earlier product, including pending larger ones.
        final List<Z> factors = new ArrayList<>(products);
        factors.addAll(smaller);
        for (final Z k : factors) {
          products.add(k.multiply(p));
        }
      }
    }
  }
}
