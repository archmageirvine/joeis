package irvine.oeis.a275;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A275121 a(n) is the smallest multiple of n that is a practical number.
 * @author Gregory Morse
 */
public class A275121 extends LambdaSequence {

  /** Construct the sequence. */
  public A275121() {
    super(1, n -> {
      final Z step = Z.valueOf(n);
      Z v = step;
      while (!Predicates.PRACTICAL.is(v)) {
        v = v.add(step);
      }
      return v;
    });
  }
}
