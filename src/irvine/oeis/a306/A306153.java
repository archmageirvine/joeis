package irvine.oeis.a306;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InverseWeighTransform;

/**
 * A306153 Inverse Weigh transform of (-1)^n * n!.
 * @author Gregory Morse
 */
public class A306153 extends InverseWeighTransform {

  /** Construct the sequence. */
  public A306153() {
    super(new LambdaSequence(1, n -> Functions.FACTORIAL.z(n).multiply((n & 1) == 0 ? 1 : -1)));
  }
}
