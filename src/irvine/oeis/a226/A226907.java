package irvine.oeis.a226;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.gf.DilatedExponentialSequence;

/**
 * A226907 G.f. satisfies: A(x) = 1 + x*exp( Sum_{n&gt;=1} A226908(n)*A(x^n)*x^n/n ), where A(x) = exp( Sum_{n&gt;=1} A226908(n)*x^n/n ).
 * Sum_{n&gt;=1} A226908(n)*x^n/n ).
 * @author Gregory Morse
 */
public class A226907 extends DilatedExponentialSequence {

  /** Construct the sequence. */
  public A226907() {
    this(new ArrayList<>(List.of(Z.ZERO)));
  }

  private final List<Z> mCoefficients = new ArrayList<>();
  private final List<Z> mLog;

  private A226907(final List<Z> log) {
    super(0, 1, 1, true, Substitution.IDENTITY, k -> log.get(Math.toIntExact(k)));
    mLog = log;
  }

  Z logarithmicDerivative() {
    return mLog.get(mLog.size() - 1);
  }

  @Override
  public Z next() {
    final Z coefficient = super.next();
    final int n = mCoefficients.size();
    if (n > 0) {
      Z log = coefficient.multiply(n);
      for (int j = 1; j < n; ++j) {
        log = log.subtract(mCoefficients.get(j).multiply(mLog.get(n - j)));
      }
      mLog.add(log);
    }
    mCoefficients.add(coefficient);
    return coefficient;
  }
}
