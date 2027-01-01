package irvine.oeis.a341;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.a003.A003961;
import irvine.oeis.transform.SimpleTransformSequence;
import java.util.function.Predicate;

/**
 * A341508 a(n) = 0 if n is nonabundant, otherwise a(n) is the number of abundant divisors of the last abundant number in the iteration x -&gt; A003961(x) (starting from x=n) before a nonabundant number is reached.
 * @author Gregory Morse
 */
public class A341508 extends SimpleTransformSequence {

  private static Z count(final Z n, final Predicate<Z> test) {
    final A003961 shift = new A003961();
    Z previous = Z.ZERO;
    Z k = n;
    while (true) {
      long count = 0;
      for (final Z d : Jaguar.factor(k).divisors()) {
        if (test.test(d)) {
          ++count;
        }
      }
      if (count == 0) {
        return previous;
      }
      previous = Z.valueOf(count);
      k = shift.a(k);
    }
  }

  protected A341508(final Predicate<Z> test) {
    super(1, new A000027(), n -> count(n, test));
  }

  /** Construct the sequence. */
  public A341508() {
    this(Predicates.ABUNDANT::is);
  }
}
