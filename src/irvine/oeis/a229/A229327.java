package irvine.oeis.a229;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.ConvolutionSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000041;

/**
 * A229327 Total sum of 5th powers of parts in all partitions of n.
 * @author Gregory Morse
 */
public class A229327 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A229327() {
    super(0, new A000041(), new LambdaSequence(0, n -> n == 0 ? Z.ZERO : Functions.SIGMA.z(5, n)));
  }
}
