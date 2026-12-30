package irvine.oeis.a359;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A359857 a(1) = 1, a(2) = 2, and let i,j represent a(n-2), a(n-1) respectively. For n &gt; 2: If only one of i,j is prime, a(n) = least novel multiple of i+j. If i,j are both prime, a(n) = least novel multiple of i*j. If both i,j are nonprime, a(n) is least novel k prime to both i and j.
 * @author Gregory Morse
 */
public class A359857 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A359857() {
    super(2);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    final boolean a = Predicates.PRIME.is(i);
    final boolean b = Predicates.PRIME.is(j);
    if (a || b) {
      return multiple(a && b ? i.multiply(j) : i.add(j));
    }
    Z t = multiple(Z.ONE);
    while (used(t) || !t.gcd(i).isOne() || !t.gcd(j).isOne()) {
      t = t.add(1);
    }
    return t;
  }
}
