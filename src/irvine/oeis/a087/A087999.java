package irvine.oeis.a087;

import java.util.function.BinaryOperator;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A087999 a(n) is the LCM of palindromic divisors of n.
 * @author Gregory Morse
 */
public class A087999 extends LambdaSequence {

  protected A087999(final BinaryOperator<Z> op) {
    super(1, n -> {
      Z v = Z.ONE;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (Predicates.PALINDROME.is(d)) {
          v = op.apply(v, d);
        }
      }
      return v;
    });
  }

  /** Construct the sequence. */
  public A087999() {
    this(Z::lcm);
  }
}
