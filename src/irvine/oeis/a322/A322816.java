package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.a048.A048675;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A322816 Lexicographically earliest sequence such that a(i) = a(j) =&gt; f(i) = f(j) for all i, j, where f(n) = A048675(n) for all other numbers, except f(n) = -1 if n is an odd prime.
 * @author Gregory Morse
 */
public class A322816 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A322816() {
    super(1, new SimpleTransformSequence(1, new A048675(), (n, v) -> n > 2 && Z.valueOf(n).isPrime() ? Z.NEG_ONE : v));
  }
}
