package irvine.oeis.a229;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.ConvolutionSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000041;

/**
 * A229331 Total sum of 9th powers of parts in all partitions of n.
 * @author Gregory Morse
 */
public class A229331 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A229331() {
    super(0, new A000041(), new LambdaSequence(0, n -> n == 0 ? Z.ZERO : Functions.SIGMA.z(9, n)));
  }
}
