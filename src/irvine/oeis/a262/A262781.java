package irvine.oeis.a262;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.ConvolutionSequence;
import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.SymmetricSumRepresentations;

/**
 * A262781 Number of ordered ways to write n as x^2 + phi(y^2) + phi(z^2) (x &gt;= 0 and 0 &lt; y &lt;= z) with y or z prime, where phi(.) is Euler's totient function given by A000010.
 * @author Gregory Morse
 */
public class A262781 extends Combiner {

  private static Z primeTotient(final Z k) {
    final Z p = Functions.PRIME.z(k.add(1));
    return p.multiply(p.subtract(1));
  }

  /** Construct the sequence. */
  public A262781() {
    // When just one index is prime its role is distinguished, otherwise take an unordered pair.
    super(1, new ConvolutionSequence(1, A262979.totients(y -> !y.isProbablePrime()),
        new SumRepresentationSequence(0, Z::square, A262781::primeTotient)),
      new SymmetricSumRepresentations(1, 2, A262781::primeTotient, Z::square), ADD);
  }
}
