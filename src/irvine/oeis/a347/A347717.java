package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A347717 Number of states of the minimal deterministic finite automaton that accepts ternary strings that represent numbers that are divisible by n.
 * @author Gregory Morse
 */
public class A347717 extends LambdaSequence {

  /** Construct the sequence. */
  public A347717() {
    super(1, n -> {
      final Q value = new Q(Z.valueOf(n)).divide(new Q(Z.valueOf(3)).pow(Functions.VALUATION.z(Z.valueOf(n),
        Z.valueOf(3)).longValueExact())).add(Functions.VALUATION.z(Z.valueOf(n), Z.valueOf(3)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
