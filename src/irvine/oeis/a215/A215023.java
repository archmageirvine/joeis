package irvine.oeis.a215;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A215023 NegaFibonacci representation for -n.
 * @author Gregory Morse
 */
public class A215023 extends LambdaSequence {

  /** Construct the sequence. */
  public A215023() {
    super(0, n -> A215022.encode(Z.valueOf(-n)));
  }
}
