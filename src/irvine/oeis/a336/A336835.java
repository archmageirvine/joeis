package irvine.oeis.a336;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.factor.util.PrimeShiftFactors;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;
import java.util.function.Predicate;

/**
 * A336835 Number of iterations of x -&gt; A003961(x) needed before the result is deficient (sigma(x) &lt; 2x), when starting from x=n.
 * @author Gregory Morse
 */
public class A336835 extends SimpleTransformSequence {

  private static Z count(final Z n, final PrimeShiftFactors shift, final Predicate<FactorSequence> done) {
    FactorSequence fs = Jaguar.factor(n);
    long steps = 0;
    while (!done.test(fs)) {
      fs = shift.shift(fs, 1);
      ++steps;
    }
    return Z.valueOf(steps);
  }

  private A336835(final Sequence seq, final PrimeShiftFactors shift, final Predicate<FactorSequence> done) {
    super(1, seq, n -> count(n, shift, done));
  }

  protected A336835(final Sequence seq, final Predicate<FactorSequence> done) {
    this(seq, new PrimeShiftFactors(false), done);
  }

  /** Construct the sequence. */
  public A336835() {
    this(new A000027(), fs -> fs.sigma().compareTo(fs.product().multiply2()) < 0);
  }
}
