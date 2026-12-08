package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A329805 Expansion of Product_{i&gt;=1, j&gt;=1} (1 + x^(i*j) + x^(2*i*j)).
 * @author Gregory Morse
 */
public class A329805 extends EulerTransform {

  /** Construct the sequence. */
  public A329805() {
    super(new LambdaSequence(1, n -> Functions.SIGMA0.z(n).subtract(n % 3 == 0 ? Functions.SIGMA0.z(n / 3) : Z.ZERO)), 1);
  }
}
