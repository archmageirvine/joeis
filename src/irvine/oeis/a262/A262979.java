package irvine.oeis.a262;

import java.util.function.Predicate;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.ConvolutionSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;
import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.a001.A001318;

/**
 * A262979 Number of ordered ways to write n as x^4 + phi(y^2) + z*(3*z-1)/2 with x &gt;= 0 and y &gt; 0, where phi(.) is Euler's totient function given by A000010.
 * @author Gregory Morse
 */
public class A262979 extends ConvolutionSequence {

  /**
   * Count positive y with phi(y^2) = n satisfying a restriction.
   * @param accept test on y
   * @return counts starting at n = 1
   */
  public static Sequence totients(final Predicate<Z> accept) {
    return new LambdaSequence(1, n -> {
      long count = 0;
      // Since phi(y^2) = y*phi(y), only divisors of n need be tested.
      for (final Z y : Jaguar.factor(n).divisors()) {
        if (Functions.PHI.z(y).multiply(y).equals(Z.valueOf(n)) && accept.test(y)) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }

  protected A262979(final Sequence sums) {
    super(1, totients(y -> true), sums);
  }

  /** Construct the sequence. */
  public A262979() {
    this(new SumRepresentationSequence(0, k -> k.pow(4), new A001318()::a));
  }
}
