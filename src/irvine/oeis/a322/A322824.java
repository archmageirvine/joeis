package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.a242.A242424;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A322824 Lexicographically earliest such sequence a that a(i) = a(j) =&gt; f(i) = f(j) for all i, j, where f(n) = 0 if n is an odd prime, and f(n) = A242424(n) for all other numbers.
 * @author Gregory Morse
 */
public class A322824 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A322824() {
    super(1, new SimpleTransformSequence(1, new A242424(), (n, v) -> n > 2 && Z.valueOf(n).isPrime() ? Z.ZERO : v));
  }
}
