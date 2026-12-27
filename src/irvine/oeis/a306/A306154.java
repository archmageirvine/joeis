package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InverseWeighTransform;

/**
 * A306154 Inverse Weigh transform of (-n)^n.
 * @author Gregory Morse
 */
public class A306154 extends InverseWeighTransform {

  /** Construct the sequence. */
  public A306154() {
    super(new LambdaSequence(1, n -> Z.valueOf(-n).pow(n)));
  }
}
