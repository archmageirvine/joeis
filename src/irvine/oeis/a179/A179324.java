package irvine.oeis.a179;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000012;

/**
 * A179324 L.g.f.: G(x) = x*exp( Sum_{n&gt;=1} G(G(x^n))/n ) where G(x) = x*exp(Sum_{n&gt;=1} a(n)*x^n/n).
 * @author Gregory Morse
 */
public class A179324 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A179324() {
    super(weightedComposition(), 1, new A000012(), 1);
  }

  private static Sequence weightedComposition() {
    final Sequence composition = new A179323();
    return new LambdaSequence(1, n -> composition.next().multiply(n));
  }
}
