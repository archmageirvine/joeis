package irvine.oeis.a198;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A198472 a(n)=q(n) if 4 | q(n)-2, and a(n)=q(n)/2 if 4 | q(n), where q(n) is the least practical number q&gt;n with 2(n+1)-q practical.
 * @author Gregory Morse
 */
public class A198472 extends LambdaSequence {

  /** Construct the sequence. */
  public A198472() {
    super(1, n -> {
      long q = n;
      do {
        ++q;
      } while (!Predicates.PRACTICAL.is(q) || !Predicates.PRACTICAL.is(2 * (n + 1) - q));
      return Z.valueOf((q & 3) == 2 ? q : q / 2);
    });
  }
}
