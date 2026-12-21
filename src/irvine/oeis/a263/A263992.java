package irvine.oeis.a263;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.ConvolutionSequence;
import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.a262.A262979;

/**
 * A263992 Number of ordered ways to write n as x^2 + 2*y^2 + phi(z^2) (x &gt;= 0, y &gt;= 0 and z &gt; 0) such that y or z has the form p-1 with p prime, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A263992 extends Combiner {

  /** Construct the sequence. */
  public A263992() {
    super(1, new ConvolutionSequence(1, A262979.totients(z -> z.add(1).isProbablePrime()),
        new SumRepresentationSequence(0, Z::square, k -> k.square().multiply2())),
      new ConvolutionSequence(1, A262979.totients(z -> !z.add(1).isProbablePrime()),
        new SumRepresentationSequence(0, Z::square, k -> Functions.PRIME.z(k.add(1)).subtract(1).square().multiply2())), ADD);
  }
}
