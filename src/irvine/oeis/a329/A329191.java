package irvine.oeis.a329;

import java.util.Collections;
import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a001.A001228;

/**
 * A329191 The prime divisors of the orders of the sporadic finite simple groups.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A329191 extends FiniteSequence {

  /** Construct the sequence. */
  public A329191() {
    super(1, FINITE, new int[0]);
    final A001228 orders = new A001228();
    final TreeSet<Z> primes = new TreeSet<>();
    Z order;
    while ((order = orders.next()) != null) {
      Collections.addAll(primes, Jaguar.factor(order).toZArray());
    }
    for (final Z p : primes) {
      add(p);
    }
  }
}
