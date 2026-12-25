package irvine.oeis.transform;

import java.util.function.Function;

import irvine.factor.factor.Jaguar;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Sums indexed by the positive divisors of an integer.
 * @author Gregory Morse
 */
public final class DivisorAggregate {

  private DivisorAggregate() { }

  /**
   * Recover an integer from an exact rational, rejecting discarded fractions.
   * @param value rational value
   * @return the integer value
   */
  public static Z integer(final Q value) {
    if (!value.isInteger()) {
      throw new ArithmeticException("Nonintegral divisor expression");
    }
    return value.toZ();
  }

  /**
   * Return the sum of the values of a function on all positive divisors.
   * @param n positive integer
   * @param term summand
   * @return the sum
   */
  public static Z sum(final Z n, final Function<Z, Z> term) {
    Z result = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      result = result.add(term.apply(d));
    }
    return result;
  }

  /**
   * Return the sum of rational values on all positive divisors.
   * @param n positive integer
   * @param term summand
   * @return the sum
   */
  public static Q sumQ(final Z n, final Function<Z, Q> term) {
    Q result = Q.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      result = result.add(term.apply(d));
    }
    return result;
  }

}
