package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A329745 Number of compositions of n with runs-resistance 2.
 * @author Gregory Morse
 */
public class A329745 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A329745() {
    super(1, new A329738().skip(), (n, v) -> v.subtract(Functions.SIGMA0.z(n)));
  }
}
